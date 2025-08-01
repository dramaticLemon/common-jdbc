package com.join.tab;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DB {
	private static final Logger log = LoggerFactory.getLogger(DB.class);


	public static Connection connect() throws SQLException {
		try {
			var jdbcUrl = DatabaseConfig.getDbUrl();
            var user = DatabaseConfig.getDbUsername();
            var password = DatabaseConfig.getDbPassword();

			Connection connetion = DriverManager.getConnection(jdbcUrl, user, password);
			connetion.setAutoCommit(false);
			return connetion;
			
		 } catch (SQLException  e) {
			log.error(e.getMessage());
            return null;
        }
	}


}
