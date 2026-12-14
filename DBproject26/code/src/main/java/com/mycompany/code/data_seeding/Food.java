package com.mycompany.code.data_seeding;

import java.time.LocalDate;

import com.mycompany.code.food.BOX;
import com.mycompany.code.food.BOX_ITEM;
import com.mycompany.code.food.BOX_OPERATION;
import com.mycompany.code.food.INVENTORY;
import com.mycompany.code.food.ITEM;
import com.mycompany.code.food.ORGANIZATION;
import com.mycompany.code.food.ORGANIZATION_OPERATION;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;

public class Food {
    private EntityManagerFactory emf;

    public Food(EntityManagerFactory emf) {
        this.emf = emf;
    }

    public static void insertItem(EntityManagerFactory emf, Long id, Long cost, String name, String category) {
        EntityManager em = emf.createEntityManager();
        try {
            // start the transaction
            em.getTransaction().begin();

            // create an object from ITEM class
            ITEM item = new ITEM(id, cost, name, category);

            // save changes
            em.persist(item);

            // committing changes
            em.getTransaction().commit();

            System.out.println("Item inserted successfully: " + name);

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            // close the connection
            em.close();
        }
    }

    public static void insertInventory(EntityManagerFactory emf, long id, long quantity,
                                       LocalDate expiryDate, LocalDate manufactoryDate, Long itemId) {
        EntityManager em = emf.createEntityManager();
        try {
            // start the transaction
            em.getTransaction().begin();

            // find the related ITEM
            ITEM item = em.find(ITEM.class, itemId);

            // create an object from INVENTORY class
            INVENTORY inv = new INVENTORY(id, quantity, expiryDate, manufactoryDate);
            inv.setItem(item);

            // save changes
            em.persist(inv);

            // committing changes
            em.getTransaction().commit();

            System.out.println("Inventory inserted successfully: ID " + id);

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            // close the connection
            em.close();
        }
    }

    public static void insertBox(EntityManagerFactory emf, String description, Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            // start the transaction
            em.getTransaction().begin();

            // create an object from BOX class
            BOX box = new BOX(description, id);

            // save changes
            em.persist(box);

            // committing changes
            em.getTransaction().commit();

            System.out.println("Box inserted successfully: " + description);

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            // close the connection
            em.close();
        }
    }

    public static void insertOrganization(EntityManagerFactory emf, Long id, String region,
                                          String nationality, String name) {
        EntityManager em = emf.createEntityManager();
        try {
            // start the transaction
            em.getTransaction().begin();

            // create an object from ORGANIZATION class
            ORGANIZATION org = new ORGANIZATION(id, region, nationality, name);

            // save changes
            em.persist(org);

            // committing changes
            em.getTransaction().commit();

            System.out.println("Organization inserted successfully: " + name);

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            // close the connection
            em.close();
        }
    }

    public static void insertOrganizationOperation(EntityManagerFactory emf, String handedAt, Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            // start the transaction
            em.getTransaction().begin();

            // create an object from ORGANIZATION_OPERATION class
            ORGANIZATION_OPERATION op = new ORGANIZATION_OPERATION(handedAt, id);

            // save changes
            em.persist(op);

            // committing changes
            em.getTransaction().commit();

            System.out.println("Organization Operation inserted successfully: ID " + id);

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            // close the connection
            em.close();
        }
    }

    public static void insertBoxItem(EntityManagerFactory emf, Long id, Long quantity, Long boxId, Long itemId) {
        EntityManager em = emf.createEntityManager();
        try {
            // start the transaction
            em.getTransaction().begin();

            // find related BOX and ITEM
            BOX box = em.find(BOX.class, boxId);
            ITEM item = em.find(ITEM.class, itemId);

            // create an object from BOX_ITEM class
            BOX_ITEM boxItem = new BOX_ITEM();
            boxItem.setId(id);
            boxItem.setQuantity(quantity);
            boxItem.setBox(box);
            boxItem.setItem(item);

            // save changes
            em.persist(boxItem);

            // committing changes
            em.getTransaction().commit();

            System.out.println("Box Item inserted successfully: ID " + id);

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            // close the connection
            em.close();
        }
    }

    public static void insertBoxOperation(EntityManagerFactory emf, Long id, Long amount,
                                          Long boxId, Long operationId) {
        EntityManager em = emf.createEntityManager();
        try {
            // start the transaction
            em.getTransaction().begin();

            // find related BOX and ORGANIZATION_OPERATION
            BOX box = em.find(BOX.class, boxId);
            ORGANIZATION_OPERATION operation = em.find(ORGANIZATION_OPERATION.class, operationId);

            // create an object from BOX_OPERATION class
            BOX_OPERATION boxOp = new BOX_OPERATION();
            boxOp.setId(id);
            boxOp.setAmount(amount);
            boxOp.setBox(box);
            boxOp.setOperation(operation);

            // save changes
            em.persist(boxOp);

            // committing changes
            em.getTransaction().commit();

            System.out.println("Box Operation inserted successfully: ID " + id);

        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            // close the connection
            em.close();
        }
    }
}
