package com.loan.understandingloan.controller;

import com.loan.understandingloan.model.Loan;
import com.loan.understandingloan.repository.CustomerRepository;
import com.loan.understandingloan.repository.LoanRepository;
import com.loan.understandingloan.repository.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
@CrossOrigin(origins = "http://localhost:5173")
public class DashboardController {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private LoanRepository loanRepository;

    @Autowired
    private PaymentRepository paymentRepository;

    @GetMapping("/stats")
    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();

        long totalCustomers = customerRepository.count();
        long activeLoans = loanRepository.countByStatus("APPROVED");
        long pendingRequests = loanRepository.countByStatus("PENDING");
        BigDecimal revenue = paymentRepository.sumTotalAmount();

        stats.put("totalCustomers", totalCustomers);
        stats.put("activeLoans", activeLoans);
        stats.put("pendingRequests", pendingRequests);
        stats.put("revenue", revenue);

        return stats;
    }

    @GetMapping("/recent-loans")
    public List<Loan> getRecentLoans() {
        return loanRepository.findTop5ByOrderByApplicationDateDesc();
    }
}
