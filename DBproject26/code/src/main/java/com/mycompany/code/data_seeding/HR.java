package com.mycompany.code.data_seeding;

import jakarta.persistence.EntityManagerFactory;

public class HR {
    private EntityManagerFactory emf;

    public HR(EntityManagerFactory emf) {
        this.emf = emf;
    }
}
