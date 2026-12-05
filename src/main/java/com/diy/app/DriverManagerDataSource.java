package com.diy.app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DriverManagerDataSource implements DataSource {

    private final String url = "jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1";
    private final String username = "sa";
    private final String password = "";

    @Override
    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, username, password);
    }
}
