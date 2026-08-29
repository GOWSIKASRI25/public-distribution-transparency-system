package com.pdtims.main;

public class DistributionCenter {
    private int centerId;
    private String centerName;
    private double totalStock;
    private double lowStockThreshold;

    public DistributionCenter(int centerId, String centerName, double totalStock, double lowStockThreshold) {
        this.centerId = centerId;
        this.centerName = centerName;
        this.totalStock = totalStock;
        this.lowStockThreshold = lowStockThreshold;
    }

    public int getCenterId() { return centerId; }
    public String getCenterName() { return centerName; }
    public double getTotalStock() { return totalStock; }
    public double getLowStockThreshold() { return lowStockThreshold; }

    public boolean isLowStock() {
        return totalStock <= lowStockThreshold;
    }

    @Override
    public String toString() {
        return "DistributionCenter{id=" + centerId + ", name='" + centerName + 
               "', stock=" + totalStock + "kg" + (isLowStock() ? " [LOW STOCK]" : "") + "}";
    }
}