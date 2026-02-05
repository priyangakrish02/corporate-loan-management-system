package com.loan.understandingloan.controller;

import com.loan.understandingloan.model.LoanType;
import com.loan.understandingloan.repository.LoanTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/loan-types")
@CrossOrigin(origins = "http://localhost:5173")
public class LoanTypeController {

    @Autowired
    private LoanTypeRepository loanTypeRepository;

    @GetMapping
    public List<LoanType> getAllLoanTypes() {
        return loanTypeRepository.findAll();
    }

    @PostMapping
    public LoanType createLoanType(@RequestBody LoanType loanType) {
        return loanTypeRepository.save(loanType);
    }
}
