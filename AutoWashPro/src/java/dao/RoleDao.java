/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.Role;
import utils.DbUtils;

/**
 *
 * @author NQ9
 */
public class RoleDao {
     public Role findByRoleCode(String roleCode) throws ClassNotFoundException, SQLException {
        String sql = "SELECT role_id, role_code, role_name, description, status "
                   + "FROM Roles "
                   + "WHERE role_code = ? AND status = 'ACTIVE'";

        try (Connection conn = DbUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, roleCode);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Role role = new Role();
                    role.setRoleId(rs.getInt("role_id"));
                    role.setRoleCode(rs.getString("role_code"));
                    role.setRoleName(rs.getString("role_name"));
                    role.setDescription(rs.getString("description"));
                    role.setStatus(rs.getString("status"));
                    return role;
                }
            }
        }

        return null;
    }

    public int getRoleIdByCode(String roleCode) throws ClassNotFoundException, SQLException {
        Role role = findByRoleCode(roleCode);
        if (role == null) {
            return -1;
        }
        return role.getRoleId();
    }
}
