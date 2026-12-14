package com.mycompany.code.food;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class BOX {
    @Id
    private Long id;
    private String description;

    public BOX() {
    }

    public BOX(String description, Long id) {
        this.description = description;
        this.id = id;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}