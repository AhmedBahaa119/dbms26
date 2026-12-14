package com.mycompany.code.food;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import java.util.ArrayList;
import java.util.List;

@Entity
public class ITEM {
    @Id
    private Long id;
    private Long cost;
    private String name, category;

    @OneToMany(mappedBy = "item")
    private List<INVENTORY> inventories = new ArrayList<>();

    public ITEM() {
    }

    public ITEM(Long id, Long cost, String name, String category) {
        this.id = id;
        this.cost = cost;
        this.name = name;
        this.category = category;
    }

    public List<INVENTORY> getInventories() {
        return inventories;
    }

    public void setInventories(List<INVENTORY> inventories) {
        this.inventories = inventories;
    }

    public Long getId() {
        return id;
    }

    public long getCost() {
        return cost;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setCost(Long cost) {
        this.cost = cost;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}