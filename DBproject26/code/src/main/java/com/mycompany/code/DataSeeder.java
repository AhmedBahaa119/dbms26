package com.mycompany.code;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.mycompany.code.donation.Donation;
import com.mycompany.code.donation.Donor;
import com.mycompany.code.donation.PaymentMethod;
import com.mycompany.code.expenses.Expenditure;
import com.mycompany.code.expenses.ExpenditureCategory;
import com.mycompany.code.food.ORGANIZATION;
import com.mycompany.code.hr.Volunteer;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.LockModeType;

public class DataSeeder {
    private EntityManagerFactory emf;

    public DataSeeder(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public Donor createDonor(String name) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Donor donor = new Donor(name);
            em.persist(donor);
            em.getTransaction().commit();
            System.out.println("ADDED DONOR " + donor.getName());
            return donor;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            System.out.println("ROLLBACK Creating Donor: " + e.getMessage());
        } finally {
            em.close();
        }
        return null;
    }

    public Donation createDonation(Long donorId, BigDecimal amount,
                                PaymentMethod method, LocalDateTime time) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            // lock the donor so two inserts can't get the same donation number
            Donor donor = em.find(Donor.class, donorId, LockModeType.PESSIMISTIC_WRITE);
            if (donor == null) {
                throw new IllegalArgumentException("No donor with id " + donorId);
            }
            Long nextId = em.createQuery(
                    "select coalesce(max(d.id), 0) + 1 from Donation d where d.donor = :donor",
                    Long.class)
                .setParameter("donor", donor)
                .getSingleResult();

            Donation donation = new Donation(donor, nextId, time, amount, method);
            em.persist(donation);
            em.getTransaction().commit();
            System.out.println("ADDED DONATION " + nextId + " for " + donor.getName());
            return donation;
        } catch (Exception e) {
            if (em.getTransaction().isActive()) em.getTransaction().rollback();
            System.out.println("ROLLBACK Creating Donation: " + e.getMessage());
        } finally {
            em.close();
        }
        return null;
    }

    public ExpenditureCategory createExpenditureCategory(String name) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            ExpenditureCategory category = new ExpenditureCategory(name);

            em.persist(category);
            em.getTransaction().commit();

            System.out.println("ADDED EXPENDITURE CATEGORY " + category.getName());
            return category;

        } catch (Exception e) {
            if (em.getTransaction().isActive())
                em.getTransaction().rollback();
            System.out.println("ROLLBACK Creating Expenditure Category");
            System.out.println("ERROR: "+e.getMessage());
        } finally {
            em.close();
        }
        return null;
    }

    public Expenditure createExpenditure(double amount, String reason, ExpenditureCategory category) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            Expenditure expenditure = new Expenditure(null, amount, reason, category);

            em.persist(expenditure);
            em.getTransaction().commit();

            System.out.println(
                    "ADDED EXPENDITURE " + expenditure.getReason() + " with amount " + expenditure.getAmount());
            return expenditure;

        } catch (Exception e) {
            if (em.getTransaction().isActive())
                em.getTransaction().rollback();
            System.out.println("ROLLBACK Creating Expenditure");
            System.out.println("ERROR: "+e.getMessage());
        } finally {
            em.close();
        }
        return null;
    }
    
    public Volunteer createTestVolunteer() {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            Volunteer v1 = new Volunteer(1, "V X", "303", "omarhadidi", LocalDate.parse("2006-05-11"));
            em.persist(v1);
            tx.commit();
            return v1;
        } catch (Exception e) {
            if(em.getTransaction().isActive()) em.getTransaction().rollback();
            System.out.println("ROLLBACK Creating Donor");
            return null;
        } finally {
            if (tx.isActive()) tx.rollback();
            em.close();
        }
    }
    public ORGANIZATION createTestOrganization() {
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();
        try {
            tx.begin();
            ORGANIZATION o1 = new ORGANIZATION(1l, "Africa", "Ethiopia", "ETH");
            return o1;
        } catch (Exception e) {
            if(em.getTransaction().isActive()) em.getTransaction().rollback();
            System.out.println("ROLLBACK Creating Donor");
            return null;
        } finally {
            if (tx.isActive()) tx.rollback();
            em.close();
        }
    }
}
