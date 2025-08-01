package com.join.tab;

import java.sql.SQLException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Repository {
	private static final Logger log = LoggerFactory.getLogger(DB.class);

	public void createTable() {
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
}
