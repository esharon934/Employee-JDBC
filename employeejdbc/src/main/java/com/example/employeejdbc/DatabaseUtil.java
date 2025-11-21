package com.example.employeejdbc;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseUtil {

    private static final Logger logger = LoggerFactory.getLogger(DatabaseUtil.class);

    private static final String URL =
            "jdbc:mysql://localhost:3306/employee_db?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "Evita1234";

    public static Connection getConnection() {
        try {
            logger.info("Trying to connect to MySQL...");
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            logger.info("Database connection successful.");
            return conn;
        } catch (SQLException e) {
            logger.error("Failed to connect to database!", e);
            return null;
        }
    }
}
