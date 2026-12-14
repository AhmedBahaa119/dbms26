package com.mycompany.code.data_seeding;

import jakarta.persistence.EntityManagerFactory;

public class Poor {
    private EntityManagerFactory emf;

    public Poor(EntityManagerFactory emf) {
        this.emf = emf;
    }
}
