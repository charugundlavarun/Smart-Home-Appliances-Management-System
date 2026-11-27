package com.smarthome.dao;

import com.smarthome.db.DBConnection;
import com.smarthome.model.Appliance;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ApplianceDAO {

    public boolean addAppliance(Appliance a) {
        String sql = "INSERT INTO appliances (name, type, room, status, power_rating_watts, added_by) " +
                     "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, a.getName());
            ps.setString(2, a.getType());
            ps.setString(3, a.getRoom());
            ps.setString(4, a.getStatus());
            ps.setDouble(5, a.getPowerRatingWatts());
            ps.setInt(6, a.getAddedBy());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Appliance> getAllAppliances(String roomFilter) {
        List<Appliance> list = new ArrayList<>();
        String sql = "SELECT * FROM appliances";
        boolean hasFilter = roomFilter != null && !roomFilter.isEmpty() && !roomFilter.equalsIgnoreCase("All");
        if (hasFilter) sql += " WHERE room = ?";
        sql += " ORDER BY appliance_id DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            if (hasFilter) ps.setString(1, roomFilter);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public Appliance getApplianceById(int id) {
        String sql = "SELECT * FROM appliances WHERE appliance_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return mapRow(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean updateAppliance(Appliance a) {
        String sql = "UPDATE appliances SET name = ?, type = ?, room = ?, power_rating_watts = ? " +
                     "WHERE appliance_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, a.getName());
            ps.setString(2, a.getType());
            ps.setString(3, a.getRoom());
            ps.setDouble(4, a.getPowerRatingWatts());
            ps.setInt(5, a.getApplianceId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteAppliance(int id) {
        String sql = "DELETE FROM appliances WHERE appliance_id = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean toggleStatus(int id) {
        Appliance current = getApplianceById(id);
        if (current == null) return false;
        String newStatus = "ON".equalsIgnoreCase(current.getStatus()) ? "OFF" : "ON";
        String updateSql = "UPDATE appliances SET status = ? WHERE appliance_id = ?";
        String logSql = "INSERT INTO usage_logs (appliance_id, status) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection()) {
            con.setAutoCommit(false);
            try (PreparedStatement ps1 = con.prepareStatement(updateSql);
                 PreparedStatement ps2 = con.prepareStatement(logSql)) {
                ps1.setString(1, newStatus);
                ps1.setInt(2, id);
                ps1.executeUpdate();
                ps2.setInt(1, id);
                ps2.setString(2, newStatus);
                ps2.executeUpdate();
                con.commit();
                return true;
            } catch (SQLException e) {
                con.rollback();
                e.printStackTrace();
                return false;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public int getCountByStatus(String status) {
        String sql = "SELECT COUNT(*) AS cnt FROM appliances WHERE status = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, status);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt("cnt");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public int getTotalCount() {
        String sql = "SELECT COUNT(*) AS cnt FROM appliances";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) return rs.getInt("cnt");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public double getEstimatedMonthlyCost(double tariffPerUnit) {
        String sql = "SELECT SUM(power_rating_watts) AS totalWatts FROM appliances WHERE status = 'ON'";
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            if (rs.next()) {
                double totalWatts = rs.getDouble("totalWatts");
                double kWhPerDay = (totalWatts / 1000.0) * 24;
                double unitsPerMonth = kWhPerDay * 30;
                return unitsPerMonth * tariffPerUnit;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    private Appliance mapRow(ResultSet rs) throws SQLException {
        return new Appliance(
                rs.getInt("appliance_id"), rs.getString("name"), rs.getString("type"),
                rs.getString("room"), rs.getString("status"), rs.getDouble("power_rating_watts"),
                rs.getInt("added_by"), rs.getTimestamp("created_at"));
    }
}
