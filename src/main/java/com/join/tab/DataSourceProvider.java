package com.join.tab;

import javax.sql.DataSource;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;

public class DataSourceProvider {
	private static final HikariDataSource dataSource;

	static {
		HikariConfig config = new HikariConfig();

		var jdbcUrl = DatabaseConfig.getDbUrl();
		var user = DatabaseConfig.getDbUsername();
		var password = DatabaseConfig.getDbPassword();

		config.setJdbcUrl(jdbcUrl);
        config.setUsername(user);
        config.setPassword(password);
        config.setMaximumPoolSize(10);

		dataSource = new HikariDataSource(config);
		dataSource.setAutoCommit(false);
	}

	 public static DataSource getDataSource() {
        return dataSource;
    }

}
