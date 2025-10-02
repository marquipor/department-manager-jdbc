
/*
 * This class handles database operations for the Department entity:
 * insert, delete, update, find by ID, and list all.
 */

package com.github.marquipor.departmentmanagerjdbc;

import java.sql.*;

public class DatabaseManager {
    
final private String DRIVER = "com.mysql.cj.jdbc.Driver";
    final private String DB_URL = "jdbc:mysql://localhost:3306/49046177b?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASSWORD = "";
    
    public int insertDepartment(Department d) throws Exception {
        int rowsInserted = 0;
        String query = "INSERT INTO Departments(code, name, location_id, manager_id) VALUES(?,?,?,?)";

        Class.forName(DRIVER);
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASSWORD);
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setInt(1, d.getCode());
            stmt.setString(2, d.getName());
            stmt.setInt(3, d.getLocationId());
            stmt.setInt(4, d.getManagerId());

            rowsInserted = stmt.executeUpdate();
        }

        return rowsInserted;
    }

    public int updateDepartment(Department d) throws Exception {
        int rowsUpdated = 0;
        String query = "UPDATE Departments SET name=?, location_id=?, manager_id=? WHERE code=?";

        Class.forName(DRIVER);
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASSWORD);
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setString(1, d.getName());
            stmt.setInt(2, d.getLocationId());
            stmt.setInt(3, d.getManagerId());
            stmt.setInt(4, d.getCode());

            rowsUpdated = stmt.executeUpdate();
        }

        return rowsUpdated;
    }

    public int deleteDepartment(Department d) throws Exception {
        int rowsDeleted = 0;
        String query = "DELETE FROM Departments WHERE code=?";

        Class.forName(DRIVER);
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASSWORD);
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setInt(1, d.getCode());
            rowsDeleted = stmt.executeUpdate();
        }

        return rowsDeleted;
    }

    public Department findDepartmentByCode(int code) throws Exception {
        Department department = null;
        String query = "SELECT code, name, location_id, manager_id FROM Departments WHERE code=?";

        Class.forName(DRIVER);
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASSWORD);
             PreparedStatement stmt = connection.prepareStatement(query)) {

            stmt.setInt(1, code);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    department = new Department(
                        rs.getInt("code"),
                        rs.getString("name"),
                        rs.getInt("location_id"),
                        rs.getInt("manager_id")
                    );
                }
            }
        }

        return department;
    }

    public String findAllDepartments() throws Exception {
        StringBuilder allResults = new StringBuilder();
        String query = "SELECT * FROM Departments";

        Class.forName(DRIVER);
        try (Connection connection = DriverManager.getConnection(DB_URL, USER, PASSWORD);
             Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                allResults.append(rs.getInt("code")).append("\t")
                          .append(rs.getString("name")).append("\t")
                          .append(rs.getInt("location_id")).append("\t")
                          .append(rs.getInt("manager_id")).append("\n");
            }
        }

        return allResults.toString();
    }
    
    public void testConnection() {
    try {
        Class.forName(DRIVER);
        try (Connection conn = DriverManager.getConnection(DB_URL, USER, PASSWORD)) {
            if (conn != null) {
                System.out.println("Connection successful!");
            } else {
                System.out.println("Connection failed!");
            }
        }
    } catch (Exception e) {
        e.printStackTrace();
    }
}
}


