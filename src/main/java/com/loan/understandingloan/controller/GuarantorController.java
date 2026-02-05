package com.loan.understandingloan.controller;

import com.loan.understandingloan.model.Guarantor;
import com.loan.understandingloan.repository.GuarantorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/guarantors")
@CrossOrigin(origins = "http://localhost:5173")
public class GuarantorController {

    @Autowired
    private GuarantorRepository guarantorRepository;

    @GetMapping
    public List<Guarantor> getAllGuarantors() {
        return guarantorRepository.findAll();
    }

    @PostMapping
    public Guarantor createGuarantor(@RequestBody Guarantor guarantor) {
        return guarantorRepository.save(guarantor);
    }
}
