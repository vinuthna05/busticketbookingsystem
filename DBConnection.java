package com.busbooking;

import java.sql.*;

public class DBConnection {

    private static Connection con;

    public static Connection getConnection() {
        try {
            if (con == null) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                con = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/busdb",
                        "root",
                        ""   // <<< Replace your MySQL password
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }
}