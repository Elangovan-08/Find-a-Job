package com.example.dao;

import java.sql.*;
import com.example.model.User;
import com.example.DBConnection;

public class UserDAO {

    // ✅ REGISTER
    public boolean registerUser(User user) {
        boolean status = false;

        try {
            System.out.println("Connecting DB...");
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO users(username, email, password) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);

            System.out.println("Username: " + user.getUsername());
            System.out.println("Email: " + user.getEmail());

            ps.setString(1, user.getUsername());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());

            int rows = ps.executeUpdate();
            System.out.println("Rows inserted = " + rows);

            status = rows > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }

    // ✅ LOGIN
    public boolean loginUser(String email, String password) {
        boolean status = false;

        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT * FROM users WHERE email=? AND password=?";
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                status = true;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return status;
    }
}