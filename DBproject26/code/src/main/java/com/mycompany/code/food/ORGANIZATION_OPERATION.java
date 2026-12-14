package com.mycompany.code.food;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class ORGANIZATION_OPERATION {
    @Id
    private Long id;
    private String handed_at;

    @ManyToOne
    private ORGANIZATION organization;

    public ORGANIZATION_OPERATION() {
    }

    public ORGANIZATION_OPERATION(String handed_at, Long id) {
        this.handed_at = handed_at;
        this.id = id;
    }

    public ORGANIZATION getOrganization() {
        return organization;
    }

    public void setOrganization(ORGANIZATION organization) {
        this.organization = organization;
    }

    public String getHanded_at() {
        return handed_at;
    }

    public void setHanded_at(String handed_at) {
        this.handed_at = handed_at;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}