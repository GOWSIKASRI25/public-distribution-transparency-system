package com.pdtims.main;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BeneficiaryDAO beneficiaryDAO = new BeneficiaryDAO();
        CenterDAO centerDAO = new CenterDAO();
        DistributionDAO distributionDAO = new DistributionDAO();

        while (true) {
        	System.out.println("\n===== Public Distribution Transparency System =====");
        	System.out.println("1. Check Beneficiary Eligibility");
        	System.out.println("2. Check Center Stock");
        	System.out.println("3. Record a Distribution (Pickup)");
        	System.out.println("4. Add New Beneficiary");
        	System.out.println("5. Add New Distribution Center");
        	System.out.println("6. Exit");
        	System.out.print("Enter your choice: ");
        	int choice = sc.nextInt();


        
            switch (choice) {
                case 1:
                    System.out.print("Enter entitlement card number: ");
                    String cardNumber = sc.next();
                    Beneficiary b = beneficiaryDAO.getBeneficiaryByCardNumber(cardNumber);
                    if (b != null) {
                        System.out.println(b);
                    } else {
                        System.out.println("No beneficiary found with that card number.");
                    }
                    break;

                case 2:
                    System.out.print("Enter center ID: ");
                    int centerId = sc.nextInt();
                    DistributionCenter center = centerDAO.getCenterById(centerId);
                    if (center != null) {
                        System.out.println(center);
                        if (center.isLowStock()) {
                            System.out.println("⚠ WARNING: Stock is running low!");
                        }
                    } else {
                        System.out.println("Center not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter beneficiary ID: ");
                    int beneficiaryId = sc.nextInt();
                    System.out.print("Enter center ID: ");
                    int cId = sc.nextInt();
                    System.out.print("Enter kg to distribute: ");
                    double kg = sc.nextDouble();
                    distributionDAO.recordDistribution(beneficiaryId, cId, kg);
                    break;


        	    case 4:
        	        sc.nextLine(); // clear buffer
        	        System.out.print("Enter beneficiary name: ");
        	        String bName = sc.nextLine();
        	        System.out.print("Enter entitlement card number: ");
        	        String newCard = sc.nextLine();
        	        System.out.print("Enter allocated kg: ");
        	        double allocKg = sc.nextDouble();
        	        beneficiaryDAO.addBeneficiary(bName, newCard, allocKg);
        	        break;

        	    case 5:
        	        sc.nextLine(); // clear buffer
        	        System.out.print("Enter center name: ");
        	        String cName = sc.nextLine();
        	        System.out.print("Enter total stock (kg): ");
        	        double stock = sc.nextDouble();
        	        System.out.print("Enter low stock threshold (kg): ");
        	        double threshold = sc.nextDouble();
        	        centerDAO.addCenter(cName, stock, threshold);
        	        break;

        	    case 6:
        	        System.out.println("Exiting... Thank you!");
        	        sc.close();
        	        return;

        	    default:
        	        System.out.println("Invalid choice. Try again.");
        	}
                    
            }
        }
    }
