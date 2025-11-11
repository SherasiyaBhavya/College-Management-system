package com.student.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    // !! IMPORTANT !!
    // Update these with your own MySQL username and password.
    private static final String DB_URL = "jdbc:mysql://localhost:3306/ajt_student_db";
    private static final String DB_USER = "root";
    private static final String DB_PASS = ""; // Or your password

    private static final String DB_DRIVER = "com.mysql.cj.jdbc.Driver";

    public static Connection getConnection() {
        Connection con = null;
        try {
            Class.forName(DB_DRIVER);
            con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
        } catch (ClassNotFoundException | SQLException e) {
            e.printStackTrace();
            // Handle exceptions properly in a real-world app
        }
        return con;
    }
}