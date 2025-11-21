package com.example.employeejdbc;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;

public class App {

    private static final Logger logger = LoggerFactory.getLogger(App.class);

    public static void main(String[] args) {

        logger.info("Application Started...");

        try (Connection conn = DatabaseUtil.getConnection()) {

            if (conn == null) {
                logger.error("Could not establish connection. Exiting...");
                return;
            }

            EmployeeDAO dao = new EmployeeDAO();

            dao.createTable(conn);

            // Insert 3 employees
            dao.insertEmployee(conn, new Employee("Alice", 50000));
            dao.insertEmployee(conn, new Employee("Bob", 60000));
            dao.insertEmployee(conn, new Employee("Charlie", 70000));

            // Fetch and display
            dao.fetchEmployees(conn);

        } catch (Exception e) {
            logger.error("Unexpected error!", e);
        }

        logger.info("Application Finished.");
    }
}
