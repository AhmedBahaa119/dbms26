package com.mycompany.code.donation;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "donation")
public class Donation {
  @EmbeddedId
  private DonationId id;

  @ManyToOne
  @MapsId("donorId")
  @JoinColumn(name = "donor_id", nullable = false)
  private Donor donor;

  @Column(name = "donation_time", nullable = false)
  private LocalDateTime donationTime;

  @Column(nullable = false, precision = 12, scale = 2)
  private BigDecimal amount;

  @Enumerated(EnumType.STRING)
  @Column(name = "payment_method", nullable = false)
  private PaymentMethod paymentMethod;

  public Donation() {
  }

  public Donation(DonationId id, Donor donor, LocalDateTime donationTime,
                  BigDecimal amount, PaymentMethod paymentMethod) {
    this.id = id;
    this.donor = donor;
    this.donationTime = donationTime;
    this.amount = amount;
    this.paymentMethod = paymentMethod;
  }

  public DonationId getId() {
    return id;
  }

  public Donor getDonor() {
    return donor;
  }

  public LocalDateTime getDonationTime() {
    return donationTime;
  }

  public BigDecimal getAmount() {
    return amount;
  }

  public PaymentMethod getPaymentMethod() {
    return paymentMethod;
  }
}
