package com.loan.understandingloan.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class LoanType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private Double maxAmount;
}
