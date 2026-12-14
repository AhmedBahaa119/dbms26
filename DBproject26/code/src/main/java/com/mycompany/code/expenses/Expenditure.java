
package com.mycompany.code.expenses;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "expenditure")
public class Expenditure {

    @Id
    private int id;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal amount;

    @Column(nullable = false, length = 255)
    private String reason;

    @ManyToOne
    @JoinColumn(name = "category_id", nullable = false)
    private ExpenditureCategory category;

    public Expenditure() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public ExpenditureCategory getCategory() {
        return category;
    }

    public void setCategory(ExpenditureCategory category) {
        this.category = category;
    }
}
