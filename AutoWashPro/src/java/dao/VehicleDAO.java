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
import model.Vehicle;
import utils.DbUtils;

/**
 *
 * @author NQ9
 */
public class VehicleDAO {
    
    private Vehicle mapVehicle(ResultSet rs) throws SQLException {
        Vehicle vehicle = new Vehicle();

        vehicle.setVehicleId(rs.getInt("vehicle_id"));
        vehicle.setCustomerId(rs.getInt("customer_id"));
        vehicle.setLicensePlate(rs.getString("license_plate"));
        vehicle.setVehicleType(rs.getString("vehicle_type"));
        vehicle.setBrand(rs.getString("brand"));
        vehicle.setModel(rs.getString("model"));
        vehicle.setColor(rs.getString("color"));
        vehicle.setStatus(rs.getString("status"));

        return vehicle;
    }
    public List<Vehicle> findActiveVehiclesByCustomerId(int customerId)
            throws ClassNotFoundException, SQLException {

        List<Vehicle> vehicles = new ArrayList<>();

        String sql = "SELECT vehicle_id, customer_id, license_plate, vehicle_type, "
                   + "brand, model, color, status "
                   + "FROM Vehicles "
                   + "WHERE customer_id = ? AND status = 'ACTIVE' "
                   + "ORDER BY vehicle_id DESC";

        try (Connection conn = DbUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, customerId);

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    vehicles.add(mapVehicle(rs));
                }
            }
        }

        return vehicles;
    }

    public Vehicle findByIdAndCustomerId(int vehicleId, int customerId)
            throws ClassNotFoundException, SQLException {

        String sql = "SELECT vehicle_id, customer_id, license_plate, vehicle_type, "
                   + "brand, model, color, status "
                   + "FROM Vehicles "
                   + "WHERE vehicle_id = ? AND customer_id = ?";

        try (Connection conn = DbUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, vehicleId);
            ps.setInt(2, customerId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapVehicle(rs);
                }
            }
        }

        return null;
    }

    public boolean existsActiveLicensePlate(int customerId, String licensePlate)
            throws ClassNotFoundException, SQLException {

        String sql = "SELECT COUNT(*) AS total "
                   + "FROM Vehicles "
                   + "WHERE customer_id = ? AND license_plate = ? AND status = 'ACTIVE'";

        try (Connection conn = DbUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, customerId);
            ps.setString(2, licensePlate);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("total") > 0;
                }
            }
        }

        return false;
    }

    public boolean existsActiveLicensePlateForOtherVehicle(int customerId, int vehicleId, String licensePlate)
            throws ClassNotFoundException, SQLException {

        String sql = "SELECT COUNT(*) AS total "
                   + "FROM Vehicles "
                   + "WHERE customer_id = ? "
                   + "AND vehicle_id <> ? "
                   + "AND license_plate = ? "
                   + "AND status = 'ACTIVE'";

        try (Connection conn = DbUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, customerId);
            ps.setInt(2, vehicleId);
            ps.setString(3, licensePlate);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("total") > 0;
                }
            }
        }

        return false;
    }

    public boolean insertVehicle(Vehicle vehicle)
            throws ClassNotFoundException, SQLException {

        String sql = "INSERT INTO Vehicles "
                   + "(customer_id, license_plate, vehicle_type, brand, model, color, status) "
                   + "VALUES (?, ?, ?, ?, ?, ?, 'ACTIVE')";

        try (Connection conn = DbUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, vehicle.getCustomerId());
            ps.setString(2, vehicle.getLicensePlate());
            ps.setString(3, vehicle.getVehicleType());
            ps.setString(4, vehicle.getBrand());
            ps.setString(5, vehicle.getModel());
            ps.setString(6, vehicle.getColor());

            return ps.executeUpdate() > 0;
        }
    }

    public boolean updateVehicle(Vehicle vehicle)
            throws ClassNotFoundException, SQLException {

        String sql = "UPDATE Vehicles "
                   + "SET license_plate = ?, vehicle_type = ?, brand = ?, model = ?, color = ?, updated_at = SYSDATETIME() "
                   + "WHERE vehicle_id = ? AND customer_id = ? AND status = 'ACTIVE'";

        try (Connection conn = DbUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, vehicle.getLicensePlate());
            ps.setString(2, vehicle.getVehicleType());
            ps.setString(3, vehicle.getBrand());
            ps.setString(4, vehicle.getModel());
            ps.setString(5, vehicle.getColor());
            ps.setInt(6, vehicle.getVehicleId());
            ps.setInt(7, vehicle.getCustomerId());

            return ps.executeUpdate() > 0;
        }
    }

    public boolean inactiveVehicle(int vehicleId, int customerId)
            throws ClassNotFoundException, SQLException {

        String sql = "UPDATE Vehicles "
                   + "SET status = 'INACTIVE', updated_at = SYSDATETIME() "
                   + "WHERE vehicle_id = ? AND customer_id = ? AND status = 'ACTIVE'";

        try (Connection conn = DbUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, vehicleId);
            ps.setInt(2, customerId);

            return ps.executeUpdate() > 0;
        }
    }

    public int countActiveVehiclesByCustomerId(int customerId)
            throws ClassNotFoundException, SQLException {

        String sql = "SELECT COUNT(*) AS total "
                   + "FROM Vehicles "
                   + "WHERE customer_id = ? AND status = 'ACTIVE'";

        try (Connection conn = DbUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, customerId);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("total");
                }
            }
        }

        return 0;
    }

    
}
