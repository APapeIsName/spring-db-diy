package com.diy.app;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JdbcConnector {

    public static JdbcConnector INSTANCE = null;
    public Connection connection = null;

    public static JdbcConnector getInstance() {
        if (INSTANCE == null) INSTANCE = new JdbcConnector();
        return INSTANCE;
    }

    public void connect(String url, String username, String password) throws SQLException {
        connection = DriverManager.getConnection(url, username, password);
    }

    public Connection getConnection() {
        return connection;
    }
}
