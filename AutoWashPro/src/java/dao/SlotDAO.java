/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Time;
import java.util.ArrayList;
import java.util.List;
import model.Slot;
import utils.DbUtils;

/**
 *
 * @author NQ9
 */
public class SlotDAO {

    private Slot mapSlot(ResultSet rs) throws SQLException {
        Slot slot = new Slot();

        slot.setSlotId(rs.getInt("slot_id"));
        slot.setSlotDate(rs.getDate("slot_date").toLocalDate());
        slot.setStartTime(rs.getTime("start_time").toLocalTime());
        slot.setEndTime(rs.getTime("end_time").toLocalTime());
        slot.setCapacity(rs.getInt("capacity"));
        slot.setStatus(rs.getString("status"));

        return slot;
    }

    public List<Slot> findAllSlots() throws ClassNotFoundException, SQLException {
        List<Slot> slots = new ArrayList<>();

        String sql = "SELECT slot_id, slot_date, start_time, end_time, capacity, status "
                + "FROM Slots "
                + "ORDER BY slot_date DESC, start_time ASC";

        try ( Connection conn = DbUtils.getConnection();  PreparedStatement ps = conn.prepareStatement(sql);  ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                slots.add(mapSlot(rs));
            }
        }

        return slots;
    }

    public List<Slot> findActiveSlots() throws ClassNotFoundException, SQLException {
        List<Slot> slots = new ArrayList<>();

        String sql = "SELECT slot_id, slot_date, start_time, end_time, capacity, status "
                + "FROM Slots "
                + "WHERE status = 'ACTIVE' "
                + "ORDER BY slot_date ASC, start_time ASC";

        try ( Connection conn = DbUtils.getConnection();  PreparedStatement ps = conn.prepareStatement(sql);  ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                slots.add(mapSlot(rs));
            }
        }

        return slots;
    }

    public Slot findById(int slotId) throws ClassNotFoundException, SQLException {
        String sql = "SELECT slot_id, slot_date, start_time, end_time, capacity, status "
                + "FROM Slots "
                + "WHERE slot_id = ?";

        try ( Connection conn = DbUtils.getConnection();  PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, slotId);

            try ( ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapSlot(rs);
                }
            }
        }

        return null;
    }

    public boolean existsSameSlot(Slot slot) throws ClassNotFoundException, SQLException {
        String sql = "SELECT COUNT(*) AS total "
                + "FROM Slots "
                + "WHERE slot_date = ? "
                + "AND start_time = CAST(? AS time) "
                + "AND end_time = CAST(? AS time)";

        try ( Connection conn = DbUtils.getConnection();  PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, Date.valueOf(slot.getSlotDate()));
            ps.setString(2, slot.getStartTime().toString());
            ps.setString(3, slot.getEndTime().toString());

            try ( ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("total") > 0;
                }
            }
        }

        return false;
    }

    public boolean existsSameSlotForOtherSlot(int slotId, Slot slot)
            throws ClassNotFoundException, SQLException {

        String sql = "SELECT COUNT(*) AS total "
                + "FROM Slots "
                + "WHERE slot_id <> ? "
                + "AND slot_date = ? "
                + "AND start_time = CAST(? AS time) "
                + "AND end_time = CAST(? AS time)";

        try ( Connection conn = DbUtils.getConnection();  PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, slotId);
            ps.setDate(2, Date.valueOf(slot.getSlotDate()));
            ps.setString(3, slot.getStartTime().toString());
            ps.setString(4, slot.getEndTime().toString());

            try ( ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("total") > 0;
                }
            }
        }

        return false;
    }

    public boolean insertSlot(Slot slot) throws ClassNotFoundException, SQLException {
        String sql = "INSERT INTO Slots "
                + "(slot_date, start_time, end_time, capacity, status) "
                + "VALUES (?, ?, ?, ?, ?)";

        try ( Connection conn = DbUtils.getConnection();  PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, Date.valueOf(slot.getSlotDate()));
            ps.setTime(2, Time.valueOf(slot.getStartTime()));
            ps.setTime(3, Time.valueOf(slot.getEndTime()));
            ps.setInt(4, slot.getCapacity());
            ps.setString(5, slot.getStatus());

            return ps.executeUpdate() > 0;
        }
    }

    public boolean updateSlot(Slot slot) throws ClassNotFoundException, SQLException {
        String sql = "UPDATE Slots "
                + "SET slot_date = ?, start_time = ?, end_time = ?, "
                + "capacity = ?, status = ?, updated_at = SYSDATETIME() "
                + "WHERE slot_id = ?";

        try ( Connection conn = DbUtils.getConnection();  PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDate(1, Date.valueOf(slot.getSlotDate()));
            ps.setTime(2, Time.valueOf(slot.getStartTime()));
            ps.setTime(3, Time.valueOf(slot.getEndTime()));
            ps.setInt(4, slot.getCapacity());
            ps.setString(5, slot.getStatus());
            ps.setInt(6, slot.getSlotId());

            return ps.executeUpdate() > 0;
        }
    }

    public boolean inactiveSlot(int slotId) throws ClassNotFoundException, SQLException {
        String sql = "UPDATE Slots "
                + "SET status = 'INACTIVE', updated_at = SYSDATETIME() "
                + "WHERE slot_id = ?";

        try ( Connection conn = DbUtils.getConnection();  PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, slotId);

            return ps.executeUpdate() > 0;
        }
    }

}
