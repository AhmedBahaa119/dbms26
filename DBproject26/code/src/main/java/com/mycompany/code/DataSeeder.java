package com.mycompany.code;

import java.time.LocalDate;

import com.mycompany.code.donation.Donor;
import com.mycompany.code.expenses.Expenditure;
import com.mycompany.code.expenses.ExpenditureCategory;
import com.mycompany.code.food.ORGANIZATION;
import com.mycompany.code.hr.Volunteer;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;

public class DataSeeder {
    private EntityManagerFactory emf;

    public DataSeeder(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public Donor createDonor(int id, String name) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            Donor d1 = new Donor(id, name);

            em.persist(d1);
            em.getTransaction().commit();

            System.out.println("ADDED DONOR " + d1.getName());
            return d1;

        } catch (Exception e) {
            if (em.getTransaction().isActive())
                em.getTransaction().rollback();
            System.out.println("ROLLBACK Creating Donor");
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
