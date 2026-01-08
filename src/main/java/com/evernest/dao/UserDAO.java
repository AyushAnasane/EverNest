package com.evernest.dao;

import com.evernest.model.User;
import com.evernest.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO {

    public User login(String email, String password) {

        System.out.println("=== UserDAO.login() called ===");

        String sql = "SELECT * FROM users WHERE email = ? AND password = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            if (con == null) {
                System.out.println("DB CONNECTION IS NULL");
                return null;
            }

            ps.setString(1, email);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("USER FOUND IN DB");

                User user = new User();
                user.setId(rs.getInt("id"));
                user.setEmail(rs.getString("email"));
                return user;
            } else {
                System.out.println("NO USER FOUND");
            }

        } catch (Exception e) {
            System.out.println("EXCEPTION IN UserDAO");
            e.printStackTrace();
        }

        return null;
    }
}
