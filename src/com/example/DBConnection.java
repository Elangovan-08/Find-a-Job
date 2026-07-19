package com.example;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {
        Connection con = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/worker_app",
                "root",
                "0810"
            );

            System.out.println("Connected to DB ✅");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
}