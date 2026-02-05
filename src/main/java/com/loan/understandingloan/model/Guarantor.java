package com.loan.understandingloan.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Guarantor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String phone;

    @ManyToOne
    @JoinColumn(name = "loan_id")
    private Loan loan;
}
