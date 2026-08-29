package com.pdtims.main;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BeneficiaryDAO {

    // Check a beneficiary's details using their entitlement card number
    public Beneficiary getBeneficiaryByCardNumber(String cardNumber) {
        String query = "SELECT * FROM Beneficiaries WHERE entitlement_card_number = ?";
        Beneficiary beneficiary = null;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, cardNumber);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                beneficiary = new Beneficiary(
                    rs.getInt("beneficiary_id"),
                    rs.getString("beneficiary_name"),
                    rs.getString("entitlement_card_number"),
                    rs.getDouble("allocated_kg")
                );
            }

        } catch (SQLException e) {
            System.out.println("Error fetching beneficiary: " + e.getMessage());
        }

        return beneficiary;
    }
    public boolean addBeneficiary(String name, String cardNumber, double allocatedKg) {
        String query = "INSERT INTO Beneficiaries (beneficiary_name, entitlement_card_number, allocated_kg) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query)) {

            stmt.setString(1, name);
            stmt.setString(2, cardNumber);
            stmt.setDouble(3, allocatedKg);
            stmt.executeUpdate();

            System.out.println("Beneficiary added successfully!");
            return true;

        } catch (SQLException e) {
            System.out.println("Error adding beneficiary: " + e.getMessage());
            return false;
        }
    }
    // Quick test
    public static void main(String[] args) {
        BeneficiaryDAO dao = new BeneficiaryDAO();
        Beneficiary b = dao.getBeneficiaryByCardNumber("EC1001");
        System.out.println(b != null ? b : "No beneficiary found with that card number");
    }
}