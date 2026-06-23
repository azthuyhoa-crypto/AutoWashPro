/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.User;
import utils.DbUtils;

/**
 *
 * @author NQ9
 */
public class UserDao {
    private User mapUser(ResultSet rs) throws SQLException {
        User user = new User();

        user.setUserId(rs.getInt("user_id"));
        user.setRoleId(rs.getInt("role_id"));
        user.setRoleCode(rs.getString("role_code"));
        user.setFullName(rs.getString("full_name"));
        user.setEmail(rs.getString("email"));
        user.setPhoneNumber(rs.getString("phone_number"));
        user.setPasswordHash(rs.getString("password_hash"));
        user.setStatus(rs.getString("status"));

        return user;
    }
    
    public User findByEmailOrPhone(String emailOrPhone) throws ClassNotFoundException, SQLException {
        String sql = "SELECT u.user_id, u.role_id, r.role_code, "
                   + "u.full_name, u.email, u.phone_number, u.password_hash, u.status "
                   + "FROM Users u "
                   + "JOIN Roles r ON u.role_id = r.role_id "
                   + "WHERE u.email = ? OR u.phone_number = ?";

        try (Connection conn = DbUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, emailOrPhone);
            ps.setString(2, emailOrPhone);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapUser(rs);
                }
            }
        }

        return null;
    }
    
    public boolean existsByEmail(String email) throws ClassNotFoundException, SQLException {
        String sql = "SELECT COUNT(*) AS total FROM Users WHERE email = ?";

        try (Connection conn = DbUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, email);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("total") > 0;
                }
            }
        }

        return false;
    }

     public boolean existsByPhoneNumber(String phoneNumber) throws ClassNotFoundException, SQLException {
        String sql = "SELECT COUNT(*) AS total FROM Users WHERE phone_number = ?";

        try (Connection conn = DbUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, phoneNumber);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("total") > 0;
                }
            }
        }

        return false;
    }
     
     
      public boolean insertUser(User user) throws ClassNotFoundException, SQLException {
        String sql = "INSERT INTO Users "
                   + "(role_id, full_name, email, phone_number, password_hash, status) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DbUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, user.getRoleId());
            ps.setString(2, user.getFullName());
            ps.setString(3, user.getEmail());
            ps.setString(4, user.getPhoneNumber());
            ps.setString(5, user.getPasswordHash());
            ps.setString(6, user.getStatus());

            return ps.executeUpdate() > 0;
        }
    }
      
      
     public String getFullNameById(int userId) throws ClassNotFoundException, SQLException {
        String sql = "SELECT full_name FROM Users WHERE user_id = ?";

        try (Connection conn = DbUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getString("full_name");
                }
            }
        }

        return null;
    } 
    
    
    
}
