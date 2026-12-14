package com.mycompany.code.data_seeding;

import jakarta.persistence.EntityManagerFactory;

public class Food {
    private EntityManagerFactory emf;

    public Food(EntityManagerFactory emf) {
        this.emf = emf;
    }

    
}
