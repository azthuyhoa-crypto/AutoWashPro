/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.ServicePackage;
import utils.DbUtils;

/**
 *
 * @author NQ9
 */
public class ServicePackageDAO {

    public List<ServicePackage> findAllServicePackages()
            throws ClassNotFoundException, SQLException {

        List<ServicePackage> services = new ArrayList<>();

        String sql = "SELECT service_id, service_code, service_name, description, "
                   + "price, duration_minutes, status "
                   + "FROM ServicePackages "
                   + "ORDER BY service_id DESC";

        try (Connection conn = DbUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                services.add(mapServicePackage(rs));
            }
        }

        return services;
    }

    public List<ServicePackage> findActiveServicePackages()
            throws ClassNotFoundException, SQLException {

        List<ServicePackage> services = new ArrayList<>();

        String sql = "SELECT service_id, service_code, service_name, description, "
                   + "price, duration_minutes, status "
                   + "FROM ServicePackages "
                   + "WHERE status = 'ACTIVE' "
                   + "ORDER BY service_id DESC";

        try (Connection conn = DbUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                services.add(mapServicePackage(rs));
            }
        }

        return services;
    }

    public ServicePackage findById(int serviceId)
            throws ClassNotFoundException, SQLException {

        String sql = "SELECT service_id, service_code, service_name, description, "
                   + "price, duration_minutes, status "
                   + "FROM ServicePackages "
                   + "WHERE service_id = ?";

        try (Connection conn = DbUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, serviceId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapServicePackage(rs);
                }
            }
        }

        return null;
    }

    public boolean existsByServiceCode(String serviceCode)
            throws ClassNotFoundException, SQLException {

        String sql = "SELECT COUNT(*) AS total "
                   + "FROM ServicePackages "
                   + "WHERE service_code = ?";

        try (Connection conn = DbUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, serviceCode);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("total") > 0;
                }
            }
        }

        return false;
    }

    public boolean existsByServiceCodeForOtherService(int serviceId, String serviceCode)
            throws ClassNotFoundException, SQLException {

        String sql = "SELECT COUNT(*) AS total "
                   + "FROM ServicePackages "
                   + "WHERE service_id <> ? AND service_code = ?";

        try (Connection conn = DbUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, serviceId);
            ps.setString(2, serviceCode);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("total") > 0;
                }
            }
        }

        return false;
    }

    public boolean insertServicePackage(ServicePackage servicePackage)
            throws ClassNotFoundException, SQLException {

        String sql = "INSERT INTO ServicePackages "
                   + "(service_code, service_name, description, price, duration_minutes, status) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = DbUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, servicePackage.getServiceCode());
            ps.setString(2, servicePackage.getServiceName());
            ps.setString(3, servicePackage.getDescription());
            ps.setBigDecimal(4, servicePackage.getPrice());
            ps.setInt(5, servicePackage.getDurationMinutes());
            ps.setString(6, servicePackage.getStatus());

            return ps.executeUpdate() > 0;
        }
    }

    public boolean updateServicePackage(ServicePackage servicePackage)
            throws ClassNotFoundException, SQLException {

        String sql = "UPDATE ServicePackages "
                   + "SET service_code = ?, service_name = ?, description = ?, "
                   + "price = ?, duration_minutes = ?, status = ?, updated_at = SYSDATETIME() "
                   + "WHERE service_id = ?";

        try (Connection conn = DbUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, servicePackage.getServiceCode());
            ps.setString(2, servicePackage.getServiceName());
            ps.setString(3, servicePackage.getDescription());
            ps.setBigDecimal(4, servicePackage.getPrice());
            ps.setInt(5, servicePackage.getDurationMinutes());
            ps.setString(6, servicePackage.getStatus());
            ps.setInt(7, servicePackage.getServiceId());

            return ps.executeUpdate() > 0;
        }
    }

    public boolean inactiveServicePackage(int serviceId)
            throws ClassNotFoundException, SQLException {

        String sql = "UPDATE ServicePackages "
                   + "SET status = 'INACTIVE', updated_at = SYSDATETIME() "
                   + "WHERE service_id = ?";

        try (Connection conn = DbUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, serviceId);

            return ps.executeUpdate() > 0;
        }
    }

    private ServicePackage mapServicePackage(ResultSet rs) throws SQLException {
        ServicePackage servicePackage = new ServicePackage();

        servicePackage.setServiceId(rs.getInt("service_id"));
        servicePackage.setServiceCode(rs.getString("service_code"));
        servicePackage.setServiceName(rs.getString("service_name"));
        servicePackage.setDescription(rs.getString("description"));
        servicePackage.setPrice(rs.getBigDecimal("price"));
        servicePackage.setDurationMinutes(rs.getInt("duration_minutes"));
        servicePackage.setStatus(rs.getString("status"));

        return servicePackage;
    }
}
