package com.mycompany.code.data_seeding;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.mycompany.code.donation.Donation;
import com.mycompany.code.donation.Donor;
import com.mycompany.code.donation.PaymentMethod;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.LockModeType;

public class Donations {
    private EntityManagerFactory emf;

    public Donations(EntityManagerFactory emf) {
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


    // TODO: Adjust the auto gen id .. looks like ai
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

}
