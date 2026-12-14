package com.mycompany.code.data_seeding;

import jakarta.persistence.EntityManagerFactory;

public class DataSeeder {
    private EntityManagerFactory emf;
    public final Donations donations;
    public final Expenses expenses;
    public final HR hr;
    public final Poor poor;
    public final Food food;

    public DataSeeder(EntityManagerFactory emf) {
        this.emf = emf;
        donations = new Donations(emf);
        expenses = new Expenses(emf);
        hr = new HR(emf);
        poor = new Poor(emf);
        food = new Food(emf);
    }
    
}
