-- Public Distribution Transparency & Inventory Management System
-- Database Schema

CREATE DATABASE pdtims;
USE pdtims;

-- Distribution Centers Table
CREATE TABLE DistributionCenters (
    center_id INT PRIMARY KEY AUTO_INCREMENT,
    center_name VARCHAR(100) NOT NULL,
    total_stock DECIMAL(6,2) NOT NULL,
    low_stock_threshold DECIMAL(6,2) DEFAULT 20.00
);

-- Beneficiaries Table
CREATE TABLE Beneficiaries (
    beneficiary_id INT PRIMARY KEY AUTO_INCREMENT,
    beneficiary_name VARCHAR(100) NOT NULL,
    entitlement_card_number VARCHAR(20) UNIQUE NOT NULL,
    allocated_kg DECIMAL(6,2) NOT NULL
);

-- Distributions Table (transaction log)
CREATE TABLE Distributions (
    distribution_id INT PRIMARY KEY AUTO_INCREMENT,
    beneficiary_id INT NOT NULL,
    center_id INT NOT NULL,
    kg_given DECIMAL(6,2) NOT NULL,
    distribution_date DATE NOT NULL,
    FOREIGN KEY (beneficiary_id) REFERENCES Beneficiaries(beneficiary_id),
    FOREIGN KEY (center_id) REFERENCES DistributionCenters(center_id)
);

-- Sample Data
INSERT INTO DistributionCenters (center_name, total_stock, low_stock_threshold)
VALUES ('Central Distribution Center', 100.00, 20.00);

INSERT INTO Beneficiaries (beneficiary_name, entitlement_card_number, allocated_kg)
VALUES
('Kumar Family', 'EC1001', 5.00),
('Raja Family', 'EC1002', 10.00),
('Devi Family', 'EC1003', 5.00);

-- Verification Queries
SELECT * FROM DistributionCenters;
SELECT * FROM Beneficiaries;
SELECT * FROM Distributions;