
package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {

        System.out.println("Starting data seeding...");

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("Charity");

        insertCategories(emf);
        insertExpenditures(emf);

        emf.close();

        System.out.println("Data seeding completed!");
    }

    // Insert categories
    static void insertCategories(EntityManagerFactory emf) {

        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            ExpenditureCategory c1 = new ExpenditureCategory();
            c1.setId(1);
            c1.setName("Logistics");

            ExpenditureCategory c2 = new ExpenditureCategory();
            c2.setId(2);
            c2.setName("Salaries");

            ExpenditureCategory c3 = new ExpenditureCategory();
            c3.setId(3);
            c3.setName("Kitchen Supplies");

            ExpenditureCategory c4 = new ExpenditureCategory();
            c4.setId(4);
            c4.setName("Utilities");

            ExpenditureCategory c5 = new ExpenditureCategory();
            c5.setId(5);
            c5.setName("Maintenance");

            em.persist(c1);
            em.persist(c2);
            em.persist(c3);
            em.persist(c4);
            em.persist(c5);

            em.getTransaction().commit();

            System.out.println("5 categories inserted.");

        } catch (Exception e) {

            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

            throw new RuntimeException(e);

        } finally {
            em.close();
        }
    }

    // Insert expenditures
    static void insertExpenditures(EntityManagerFactory emf) {

        EntityManager em = emf.createEntityManager();

        try {
            em.getTransaction().begin();

            Expenditure e1 = new Expenditure();
            e1.setId(1);
            e1.setAmount(new BigDecimal("1500.00"));
            e1.setReason("Truck fuel for delivery");
            e1.setCategory(em.find(ExpenditureCategory.class, 1));

            Expenditure e2 = new Expenditure();
            e2.setId(2);
            e2.setAmount(new BigDecimal("800.00"));
            e2.setReason("Van rental for food distribution");
            e2.setCategory(em.find(ExpenditureCategory.class, 1));

            Expenditure e3 = new Expenditure();
            e3.setId(3);
            e3.setAmount(new BigDecimal("12000.00"));
            e3.setReason("Monthly kitchen staff salaries");
            e3.setCategory(em.find(ExpenditureCategory.class, 2));

            Expenditure e4 = new Expenditure();
            e4.setId(4);
            e4.setAmount(new BigDecimal("3500.50"));
            e4.setReason("Rice and cooking oil purchase");
            e4.setCategory(em.find(ExpenditureCategory.class, 3));

            Expenditure e5 = new Expenditure();
            e5.setId(5);
            e5.setAmount(new BigDecimal("1200.00"));
            e5.setReason("Gas cylinders for kitchen");
            e5.setCategory(em.find(ExpenditureCategory.class, 3));

            Expenditure e6 = new Expenditure();
            e6.setId(6);
            e6.setAmount(new BigDecimal("650.75"));
            e6.setReason("Electricity bill");
            e6.setCategory(em.find(ExpenditureCategory.class, 4));

            Expenditure e7 = new Expenditure();
            e7.setId(7);
            e7.setAmount(new BigDecimal("300.00"));
            e7.setReason("Water bill");
            e7.setCategory(em.find(ExpenditureCategory.class, 4));

            Expenditure e8 = new Expenditure();
            e8.setId(8);
            e8.setAmount(new BigDecimal("950.00"));
            e8.setReason("Oven repair");
            e8.setCategory(em.find(ExpenditureCategory.class, 5));

            em.persist(e1);
            em.persist(e2);
            em.persist(e3);
            em.persist(e4);
            em.persist(e5);
            em.persist(e6);
            em.persist(e7);
            em.persist(e8);

            em.getTransaction().commit();

            System.out.println("8 expenditures inserted.");

        } catch (Exception e) {

            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

            throw new RuntimeException(e);

        } finally {
            em.close();
        }
    }
}
