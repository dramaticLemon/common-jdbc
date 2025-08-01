package com.join.tab.repo;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.join.tab.DB;
import com.join.tab.DataSourceProvider;
import com.join.tab.entity.Product;

public class Repository {
	private static final Logger log = LoggerFactory.getLogger(DB.class);

	public static void createTable() {
		Connection conn = null;
		Statement stmt = null;

		var sql = """
			CREATE TABLE IF NOT EXISTS products (
			id SERIAL PRIMARY KEY,
			name VARCHAR(255) NOT NULL,
			price DECIMAL(10, 2) NOT NULL
            );
		""";		
				
		try {
			conn = DataSourceProvider.getDataSource().getConnection();
			stmt = conn.createStatement();
			stmt.executeUpdate(sql);
			conn.commit();
		} catch (SQLException e) {
			log.error("Error create table: " + e.getMessage());
			if (conn != null) {
				try {
					conn.rollback();
				} catch (SQLException ex) {
					log.error("Rollback failed: " + ex.getMessage());
				}
			}
		} finally {
			try {
				if (stmt != null) stmt.close();
            	if (conn != null) conn.close();
			} catch (SQLException ex) {
				log.error("Close failed: " + ex.getMessage());
			}
		}
	}

	public static int add(Product product) {
		Connection conn = null;
		PreparedStatement pstmt = null;

		var sql = "insert into products(name,  price)" + "values(?,?)";
		try {
			conn = DataSourceProvider.getDataSource().getConnection();
			pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
			
			pstmt.setString(1, product.getName());
			pstmt.setDouble(2, product.getPrice());

			int insertedRow = pstmt.executeUpdate();
			if (insertedRow > 0) {
				var rs = pstmt.getGeneratedKeys();
				if (rs.next()) {
					return rs.getInt(1);
			}
		}
        } catch (SQLException e) {
            log.error(
				"Error adding product: " + e.getMessage());
			if (conn != null) {
				try {
					conn.rollback();
				} catch (SQLException ex) {
					log.error("Rollback failed: " + ex.getMessage());
				}
			}
        } finally {
			try {
				if (pstmt != null) pstmt.close();
            	if (conn != null) conn.close();
			} catch (SQLException ex) {
				log.error("Close failed: " + ex.getMessage());
			}
		}
        return -1;
	}

	public static void add(List<Product> products) {
		Connection conn = null;
		PreparedStatement pstmt = null;

		var sql = "INSERT INTO products(name, price) "
                + "VALUES(?,?)";
		try {
			conn = DataSourceProvider.getDataSource().getConnection();
            pstmt = conn.prepareStatement(sql); 
            for (var product : products) {
                 pstmt.setString(1, product.getName());
                 pstmt.setDouble(2, product.getPrice());
                 pstmt.addBatch();
             }
             pstmt.executeBatch();
        } catch (SQLException e) {
            log.error("Added products failed: " + e.getMessage());
			if (conn != null) {
				try {
					conn.rollback();
				} catch (SQLException ex) {
					log.error("Rollback failed: " + ex.getMessage());
				}
			}
         } finally {
			try {
				if (pstmt != null) pstmt.close();
            	if (conn != null) conn.close();
			} catch (SQLException ex) {
				log.error("Close failed: " + ex.getMessage());
			}
		}
	}

	public static List<Product> findAll() {
		String sql = "SELECT id, name, price FROM products ORDER BY name";
		List<Product> products = new ArrayList<>();

		try (Connection conn = DataSourceProvider.getDataSource().getConnection();
			Statement stmt = conn.createStatement();
			ResultSet rs = stmt.executeQuery(sql)) {

			while (rs.next()) {
				Product product = new Product(
					rs.getInt("id"),
					rs.getString("name"),
					rs.getDouble("price")
				);
				products.add(product);
			}

		} catch (SQLException e) {
			log.error("Finding products failed: " + e.getMessage());
		}

		return products;
	}


	public static Product findById(int id) {
		String sql = "SELECT id, name, price FROM products WHERE id = ?";

		try (Connection conn = DataSourceProvider.getDataSource().getConnection();
			PreparedStatement pstmt = conn.prepareStatement(sql)) {

			pstmt.setInt(1, id);
			try (ResultSet rs = pstmt.executeQuery()) {
				if (rs.next()) {
					return new Product(
						rs.getInt("id"),
						rs.getString("name"),
						rs.getDouble("price")
					);
				}
			}

		} catch (SQLException e) {
			log.error("Finding product failed: " + e.getMessage());
		}

		return null;
	}

	public static int update(int id, String name, double price) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		var sql  = "UPDATE products "
                + "SET name = ?, price= ? "
                + "WHERE id = ?";

		int affectedRows = 0;
		try {
			conn = DataSourceProvider.getDataSource().getConnection();
            pstmt = conn.prepareStatement(sql);
            pstmt.setString(1, name);
            pstmt.setDouble(2, price);
            pstmt.setInt(3, id);
            affectedRows = pstmt.executeUpdate();
       } catch (SQLException e) {
            log.error("Update failed: " + e.getMessage());
			if (conn != null) {
				try {
					conn.rollback();
				} catch (SQLException ex) {
					log.error("Rollback failed: " + ex.getMessage());
				}
			}
         } finally {
			try {
				if (pstmt != null) pstmt.close();
            	if (conn != null) conn.close();
			} catch (SQLException ex) {
				log.error("Close failed: " + ex.getMessage());
			}
		}
        return affectedRows;
	}

	public static int delete(int id) {
		Connection conn = null;
		PreparedStatement pstmt = null;
		var sql = "delete from products where id=?";

		try {
			conn = DataSourceProvider.getDataSource().getConnection();
			pstmt = conn.prepareStatement(sql);
			
			pstmt.setInt(1, id);
            return pstmt.executeUpdate();
		} catch (SQLException e) {
            log.error("Delete failed: " + e.getMessage());
			if (conn != null) {
				try {
					conn.rollback();
				} catch (SQLException ex) {
					log.error("Rollback failed: " + ex.getMessage());
				}
			}
         } finally {
			try {
				if (pstmt != null) pstmt.close();
            	if (conn != null) conn.close();
			} catch (SQLException ex) {
				log.error("Close failed: " + ex.getMessage());
			}
		}

		return 0;
	}

}
