package com.loan.understandingloan.repository;

import com.loan.understandingloan.model.Loan;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LoanRepository extends JpaRepository<Loan, Long> {
    long countByStatus(String status);

    List<Loan> findTop5ByOrderByApplicationDateDesc();
}
