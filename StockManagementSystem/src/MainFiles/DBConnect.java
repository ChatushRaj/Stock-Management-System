/*
 * Copyright (c) 2026 Chatush Raj Thotamsetty. All rights reserved.
 * Not licensed for reuse - see LICENSE in the repository root.
 */
package MainFiles;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Central JDBC connection helper.
 *
 * Credentials are never hardcoded: they are read from environment variables.
 *
 *   DB_URL       (optional) defaults to jdbc:mysql://localhost:3306/fs
 *   DB_USER      MySQL username
 *   DB_PASSWORD  MySQL password
 *
 * The MySQL Connector/J driver in lib/ registers itself automatically (JDBC 4),
 * so no Class.forName call is needed.
 */
public final class DBConnect {

    private static final String DEFAULT_URL = "jdbc:mysql://localhost:3306/fs";

    private DBConnect() {
    }

    /**
     * Opens a new connection to the database.
     *
     * @return an open connection, or {@code null} if the connection could not be made
     *         (callers show a friendly error message in that case)
     */
    public static Connection ConnectDb() {
        String url = envOrDefault("DB_URL", DEFAULT_URL);
        String user = envOrDefault("DB_USER", "root");
        String password = envOrDefault("DB_PASSWORD", "");
        try {
            return DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            System.err.println("Database connection failed: " + e.getMessage());
            return null;
        }
    }

    private static String envOrDefault(String name, String fallback) {
        String value = System.getenv(name);
        return (value == null || value.isEmpty()) ? fallback : value;
    }
}
