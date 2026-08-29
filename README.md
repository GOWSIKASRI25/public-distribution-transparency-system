## Project Structure
com.pdtims.main
├── DBConnection.java        // JDBC connection setup
├── Beneficiary.java         // Beneficiary model class
├── DistributionCenter.java  // Distribution center model class (includes isLowStock() check)
├── BeneficiaryDAO.java      // Beneficiary lookup queries
├── CenterDAO.java           // Center lookup queries
├── DistributionDAO.java     // Transactional pickup recording (deduct + log)
└── MainApp.java             // Console menu tying everything together

## How to Run
1. Create the MySQL database (schema in the SQL section of this repo)
2. Update DBConnection.java with your MySQL username and password
3. Add the MySQL Connector/J jar to your project's build path
4. Run MainApp.java

## Motivation
This project was inspired by a real-world observation of India's Public Distribution System (PDS), where ration/entitlement card holders sometimes cannot verify shop stock before traveling to collect their monthly allocation. While government systems like ePOS track distribution centrally, beneficiaries themselves often lack an easy way to check real-time availability — this project targets that specific transparency gap with a simplified prototype.

## Future Enhancements
- Web/mobile front-end for beneficiaries to self-check stock
- Multi-center support with location-based lookup
- SMS/notification alerts for low stock or upcoming eligibility
