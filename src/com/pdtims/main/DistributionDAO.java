package com.pdtims.main;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Date;

public class DistributionDAO {

	public boolean recordDistribution(int beneficiaryId, int centerId, double kgGiven) {
	    // Check current stock first
	    DistributionCenter center = new CenterDAO().getCenterById(centerId);
	    if (center == null) {
	        System.out.println("Center not found.");
	        return false;
	    }
	    if (kgGiven > center.getTotalStock()) {
	        System.out.println("Not enough stock available! Current stock: " + center.getTotalStock() + "kg");
	        return false;
	    }

	    String updateStockQuery = "UPDATE DistributionCenters SET total_stock = total_stock - ? WHERE center_id = ?";
	    // ...rest stays exactly the same as before

        String insertLogQuery = "INSERT INTO Distributions (beneficiary_id, center_id, kg_given, distribution_date) VALUES (?, ?, ?, ?)";

        Connection conn = null;

        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false); // Start transaction

            // Step 1: Deduct stock
            PreparedStatement updateStmt = conn.prepareStatement(updateStockQuery);
            updateStmt.setDouble(1, kgGiven);
            updateStmt.setInt(2, centerId);
            updateStmt.executeUpdate();

            // Step 2: Log the distribution
            PreparedStatement insertStmt = conn.prepareStatement(insertLogQuery);
            insertStmt.setInt(1, beneficiaryId);
            insertStmt.setInt(2, centerId);
            insertStmt.setDouble(3, kgGiven);
            insertStmt.setDate(4, new Date(System.currentTimeMillis()));
            insertStmt.executeUpdate();

            conn.commit(); // Both succeeded — save changes permanently
            System.out.println("Distribution recorded successfully!");
            return true;

        } catch (SQLException e) {
            System.out.println("Transaction failed, rolling back: " + e.getMessage());
            try {
                if (conn != null) conn.rollback(); // Undo both if either failed
            } catch (SQLException ex) {
                System.out.println("Rollback failed: " + ex.getMessage());
            }
            return false;

        } finally {
            try {
                if (conn != null) conn.setAutoCommit(true);
                if (conn != null) conn.close();
            } catch (SQLException e) {
                System.out.println("Error closing connection: " + e.getMessage());
            }
        }
    }

    // Quick test
    public static void main(String[] args) {
        DistributionDAO dao = new DistributionDAO();
        dao.recordDistribution(1, 1, 5.00); // beneficiary_id=1, center_id=1, 5kg given
    }
}