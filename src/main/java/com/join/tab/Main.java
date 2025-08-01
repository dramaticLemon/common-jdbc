package com.join.tab;

import java.sql.SQLException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Main {
	private static final Logger log = LoggerFactory.getLogger(Main.class);

		public static void main(String[] args) {
		try(var connection = DB.connect()) {
			System.out.println("Connectes to the PostgreSQL database");
		} catch (SQLException e) {
			log.error(e.getMessage());
		}
	}
}
