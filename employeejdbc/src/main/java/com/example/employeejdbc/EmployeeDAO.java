package com.example.employeejdbc;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;

public class EmployeeDAO {

    private static final Logger logger = LoggerFactory.getLogger(EmployeeDAO.class);

    public void createTable(Connection conn) {
        String sql = """
            CREATE TABLE IF NOT EXISTS Employee (
                id INT PRIMARY KEY AUTO_INCREMENT,
                name VARCHAR(100),
                salary DOUBLE
            );
        """;

        try (Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
            logger.info("Employee table created or already exists.");
        } catch (SQLException e) {
            logger.error("Table creation error!", e);
        }
    }

    public void insertEmployee(Connection conn, Employee emp) {
        String sql = "INSERT INTO Employee(name, salary) VALUES (?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, emp.getName());
            ps.setDouble(2, emp.getSalary());

            int affected = ps.executeUpdate();
            logger.info("Inserted {} row(s).", affected);

        } catch (SQLException e) {
            logger.error("Data insertion error!", e);
        }
    }

    public void fetchEmployees(Connection conn) {
        String sql = "SELECT * FROM Employee";

        logger.info("Fetching employee records...");
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Employee emp = new Employee(
                        rs.getInt("id"),
                        rs.getString("name"),
                        rs.getDouble("salary")
                );
                System.out.println(emp);
            }

        } catch (SQLException e) {
            logger.error("Error fetching employees!", e);
        }
        logger.info("Finished fetching employees.");
    }
}
