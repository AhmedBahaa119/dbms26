package com.mycompany.code;

import com.mycompany.code.data_seeding.DataSeeder;
import com.mycompany.code.poor.PoorRegion;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.math.BigDecimal;
import java.time.LocalDate;

public class Code {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("myPU");
        System.out.println("Hibernate initialized and schema updated.");

        // Data Seeding
        DataSeeder ds = new DataSeeder(emf);
        
        ds.hr.createBranch(2, "Egypt", "Giza", "Sheikh Zayed", "10 El-Sheikh Zayed St");
        ds.hr.createDepartment(2, "Operations", 2);
        ds.hr.createWorker(3, "Youssef Adel", "30004120105511", "youssef@charity.org",LocalDate.of(2000, 4, 12), new BigDecimal("7500.00"), "Operations Lead",2, null, "01099887766");
        ds.hr.assignManager(2, 3);
        ds.hr.createVolunteer(2, "Nour Tarek", "30407110104422", "nour@example.com",LocalDate.of(2004, 7, 11));
        ds.hr.createVolunteersAt(2, 2, LocalDate.of(2026, 3, 1), "Delivery", null);
        
        // ds.createDonor(2, "Mr Y");

        // ExpenditureCategory testCategory = ds.createExpenditureCategory("Test Category 2");
        // ds.createExpenditure(100.0, "Test Expenditure", testCategory);
        ds.donations.createDonor("Mr Z3");

        PoorRegion imbaba = ds.poor.createPoorRegion(4, "Egypt", "Giza", "Imbaba", "15 El-Wehda St");
        PoorRegion abnub = ds.poor.createPoorRegion(5, "Egypt", "Assiut", "Abnub", "3 El-Gomhoria St");
        if (imbaba != null) {
            ds.poor.createPoorFamily("Mahmoud Ibrahim", new BigDecimal("2500.00"), imbaba.getId());
            ds.poor.createPoorFamily("Samira Fathy", new BigDecimal("1800.00"), imbaba.getId());
        }
        if (abnub != null) {
            ds.poor.createPoorFamily("Ragab Sayed", new BigDecimal("1200.00"), abnub.getId());
        }
        
        // ds.createTestVolunteer();

        emf.close();
    }
}
