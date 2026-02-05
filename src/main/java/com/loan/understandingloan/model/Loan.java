package com.loan.understandingloan.model;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Entity
public class Loan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private BigDecimal amount;
    private Double interestRate;
    private Integer durationMonths;
    private String status; // PENDING, APPROVED, REJECTED, PAID
    private LocalDate applicationDate;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;
}
