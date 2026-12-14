package com.mycompany.code.poor;


import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "poor_family")
public class PoorFamily {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String breadWinnerName;
    private BigDecimal monthlyIncome;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "region_id")
    private PoorRegion region;

    public PoorFamily() {
    }

    public PoorFamily(String breadWinnerName, BigDecimal monthlyIncome, PoorRegion region) {
        this.breadWinnerName = breadWinnerName;
        this.monthlyIncome = monthlyIncome;
        if (region != null) {
            region.addPoorFamily(this);
        }
    }

    public Long getId() {
        return id;
    }

    public String getBreadWinnerName() {
        return breadWinnerName;
    }

    public void setBreadWinnerName(String breadWinnerName) {
        this.breadWinnerName = breadWinnerName;
    }

    public BigDecimal getMonthlyIncome() {
        return monthlyIncome;
    }

    public void setMonthlyIncome(BigDecimal monthlyIncome) {
        this.monthlyIncome = monthlyIncome;
    }

    public PoorRegion getRegion() {
        return region;
    }

    // Package-private: use addPoorFamily/removePoorFamily to keep both sides in sync
    void setRegion(PoorRegion region) {
        this.region = region;
    }
}
