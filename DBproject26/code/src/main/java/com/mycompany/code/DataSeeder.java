package com.mycompany.code;

import java.time.LocalDate;

import com.mycompany.code.donation.Donor;
import com.mycompany.code.food.ORGANIZATION;
import com.mycompany.code.hr.Volunteer;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;

public class DataSeeder {
    private EntityManagerFactory emf;
    public DataSeeder(EntityManagerFactory emf){
        this.emf = emf;
    }
    public Donor createDonor(int id, String name){
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();

            Donor d1= new Donor(id, name);

            em.persist(d1);
            em.getTransaction().commit();

            System.out.println("ADDED DONOR " + d1.getName());
            return d1;
            
        } catch (Exception e) {
            if(em.getTransaction().isActive()) em.getTransaction().rollback();
            System.out.println("ROLLBACK Creating Donor");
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
