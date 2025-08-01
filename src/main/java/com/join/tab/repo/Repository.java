package com.join.tab.repo;

import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.join.tab.DB;
import com.join.tab.entity.Product;

public class Repository {
	private static final Logger log = LoggerFactory.getLogger(DB.class);

	public static void createTable() {
		var sql = "CREATE TABLE products (" +
                "    id SERIAL PRIMARY KEY," +
                "    name VARCHAR(255) NOT NULL," +
                "    price DECIMAL(10, 2) NOT NULL" +
                ");";
		try (var conn = DB.connect();
			 var stmt = conn.createStatement()) {
			stmt.executeUpdate(sql);
		} catch (SQLException e) {
			log.error(e.getMessage());
		}
	}

	public static int add(Product product) {
		var sql = "insert into products(name,  price)" + "values(?,?)";
		try (var conn =  DB.connect();
			var pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
			// bind the values
			pstmt.setString(1, product.getName());
			pstmt.setDouble(2, product.getPrice());
			// execute the INSERT statement and get the inserted id
			int insertedRow = pstmt.executeUpdate();
			if (insertedRow > 0) {
				var rs = pstmt.getGeneratedKeys();
				if (rs.next()) {
					return rs.getInt(1);
				}
			}
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return -1;
	}

	public static void add(List<Product> products) {
		var sql = "INSERT INTO products(name, price) "
                + "VALUES(?,?)";
		try (var conn =  DB.connect();
             var pstmt = conn.prepareStatement(sql)) {
             for (var product : products) {
                 pstmt.setString(1, product.getName());
                 pstmt.setDouble(2, product.getPrice());
                 pstmt.addBatch();
             }
             pstmt.executeBatch();
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
	}

	public static List<Product> findAll() {
		var products = new ArrayList<Product>();

		var sql = "SELECT id, name, price FROM products ORDER BY name";
		try (var conn =  DB.connect();
             var stmt = conn.createStatement()) {
            var rs = stmt.executeQuery(sql);
            while (rs.next()) {
                var product = new Product(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("price"));
                products.add(product);
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return products;
	}

	public static Product findById(int id) {
		var sql = "SELECT id, name, price FROM products WHERE id=?";
		try (var conn =  DB.connect();
             var pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            var rs = pstmt.executeQuery();
            if (rs.next()) {
                return new Product(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getDouble("price")
                );
            }
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return null;
	}

	public static int update(int id, String name, double price) {
		var sql  = "UPDATE products "
                + "SET name = ?, price= ? "
                + "WHERE id = ?";

		int affectedRows = 0;
		try (var conn  = DB.connect();
             var pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, name);
            pstmt.setDouble(2, price);
            pstmt.setInt(3, id);
            affectedRows = pstmt.executeUpdate();
        } catch (SQLException e) {
            log.error(e.getMessage());
        }
        return affectedRows;
	}

	public static int delete(int id) {
		var sql = "delete from products where id=?";

		try (var conn = DB.connect();
			 var pstmt = conn.prepareStatement(sql)) {
			
			pstmt.setInt(1, id);
            return pstmt.executeUpdate();
		} catch (SQLException e) {
            log.error(e.getMessage());
        }

		return 0;
	}

}
