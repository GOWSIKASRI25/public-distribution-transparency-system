package com.pdtims.main;

public class Beneficiary {
    private int beneficiaryId;
    private String beneficiaryName;
    private String entitlementCardNumber;
    private double allocatedKg;

    public Beneficiary(int beneficiaryId, String beneficiaryName, String entitlementCardNumber, double allocatedKg) {
        this.beneficiaryId = beneficiaryId;
        this.beneficiaryName = beneficiaryName;
        this.entitlementCardNumber = entitlementCardNumber;
        this.allocatedKg = allocatedKg;
    }

    public int getBeneficiaryId() { return beneficiaryId; }
    public String getBeneficiaryName() { return beneficiaryName; }
    public String getEntitlementCardNumber() { return entitlementCardNumber; }
    public double getAllocatedKg() { return allocatedKg; }

    @Override
    public String toString() {
        return "Beneficiary{id=" + beneficiaryId + ", name='" + beneficiaryName + 
               "', card='" + entitlementCardNumber + "', allocatedKg=" + allocatedKg + "}";
    }
}