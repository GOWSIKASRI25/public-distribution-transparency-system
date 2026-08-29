package com.pdtims.main;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CenterDAO {

    public DistributionCenter getCenterById(int centerId) {
        String query = "SELECT * FROM DistributionCenters WHERE center_id = ?";
        DistributionCenter center = null;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setInt(1, centerId);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                center = new DistributionCenter(
                    rs.getInt("center_id"),
                    rs.getString("center_name"),
                    rs.getDouble("total_stock"),
                    rs.getDouble("low_stock_threshold")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error fetching center: " + e.getMessage());
        }

        return center;
    }

    // Quick test
    public boolean addCenter(String name, double totalStock, double lowStockThreshold) {
        String query = "INSERT INTO DistributionCenters (center_name, total_stock, low_stock_threshold) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, name);
            stmt.setDouble(2, totalStock);
            stmt.setDouble(3, lowStockThreshold);
            stmt.executeUpdate();

            System.out.println("Center added successfully!");
            return true;

        } catch (SQLException e) {
            System.out.println("Error adding center: " + e.getMessage());
            return false;
        }
    }
    
    public static void main(String[] args) {
        CenterDAO dao = new CenterDAO();
        DistributionCenter center = dao.getCenterById(1);

        if (center != null) {
            System.out.println(center);
            if (center.isLowStock()) {
                System.out.println("⚠ WARNING: Stock is running low!");
            } else {
                System.out.println("Stock level is healthy.");
            }
        } else {
            System.out.println("Center not found.");
        }
    }
}