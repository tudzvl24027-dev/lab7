package com.lab7.dao;

import java.io.InputStream;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

import com.lab7.entity.User;

public class UserDAO {
    private static String DB_URL;
    private static String DB_USER;
    private static String DB_PASSWORD;

    static {
        try (InputStream input = UserDAO.class.getClassLoader().getResourceAsStream("db.properties")) {
            Properties prop = new Properties();
            if (input == null) {
                throw new RuntimeException("Không tìm thấy db.properties");
            }
            prop.load(input);
            DB_URL = prop.getProperty("db.url");
            DB_USER = prop.getProperty("db.username");
            DB_PASSWORD = prop.getProperty("db.password");
            String driver = prop.getProperty("db.driver");
            Class.forName(driver);
        } catch (Exception e) {
            throw new RuntimeException("Lỗi cấu hình database", e);
        }
    }

    private Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

    public User findByUsername(String username) throws SQLException {
        String sql = "SELECT id, username, password, fullname, admin FROM Users WHERE username = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new User(rs.getInt("id"), rs.getString("username"),
                        rs.getString("password"), rs.getString("fullname"),
                        rs.getBoolean("admin"));
            }
        }
        return null;
    }

    public User authenticateByStoredProcedure(String username, String password) throws SQLException {
        String sql = "{call sp_AuthenticateUser(?, ?)}";
        try (Connection conn = getConnection();
             CallableStatement cs = conn.prepareCall(sql)) {
            cs.setString(1, username);
            cs.setString(2, password);
            ResultSet rs = cs.executeQuery();
            if (rs.next()) {
                return new User(rs.getInt("id"), rs.getString("username"),
                        null, rs.getString("fullname"), rs.getBoolean("admin"));
            }
        }
        return null;
    }

    public User authenticate(String username, String password) throws SQLException {
        User user = authenticateByStoredProcedure(username, password);
        if (user != null) return user;
        user = findByUsername(username);
        if (user != null && user.getPassword().equals(password)) {
            return user;
        }
        return null;
    }

    public List<User> getUsersForUser(User currentUser) throws SQLException {
        List<User> users = new ArrayList<>();
        String sql;
        if (currentUser.isAdmin()) {
            sql = "SELECT id, username, fullname, admin FROM Users";
        } else {
            sql = "SELECT id, username, fullname, admin FROM Users WHERE id = ?";
        }
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            if (!currentUser.isAdmin()) {
                ps.setInt(1, currentUser.getId());
            }
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                User u = new User();
                u.setId(rs.getInt("id"));
                u.setUsername(rs.getString("username"));
                u.setFullname(rs.getString("fullname"));
                u.setAdmin(rs.getBoolean("admin"));
                users.add(u);
            }
        }
        return users;
    }

    public void logAccessToDatabase(String username, String uri, String ip) {
        String sql = "{call sp_LogAccess(?, ?, ?)}";
        try (Connection conn = getConnection();
             CallableStatement cs = conn.prepareCall(sql)) {
            cs.setString(1, username);
            cs.setString(2, uri);
            cs.setString(3, ip);
            cs.execute();
        } catch (SQLException e) {
            System.err.println("Lỗi ghi log: " + e.getMessage());
        }
    }
}