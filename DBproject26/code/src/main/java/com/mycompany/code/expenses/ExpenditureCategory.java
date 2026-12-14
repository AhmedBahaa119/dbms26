
package com.mycompany.code.expenses;

import jakarta.persistence.*;

@Entity
@Table(name = "expenditure_category")
public class ExpenditureCategory{

    @Id
    private int id;

    @Column(nullable = false, length = 100, unique = true)
    private String name;

    public ExpenditureCategory() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
