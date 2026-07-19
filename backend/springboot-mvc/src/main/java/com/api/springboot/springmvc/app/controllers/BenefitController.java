package com.api.springboot.springmvc.app.controllers;
import com.api.springboot.springmvc.app.entities.Benefit;
import com.api.springboot.springmvc.app.services.BenefitService;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class BenefitController {

    private final BenefitService benefitService;

    public BenefitController(BenefitService benefitService) {
        this.benefitService = benefitService;
    }

    @GetMapping("/employees/{employeeId}/benefits")
    public List<Benefit> listarEmployees(@PathVariable Long employeeId) {
        return benefitService.listEmployees(employeeId);
    }

    @PostMapping("/employees/{employeeId}/benefits")
    public Benefit create(@PathVariable Long employeeId, @Valid @RequestBody Benefit benefit) {
        return benefitService.create(employeeId, benefit);
    }

    @PutMapping("/benefits/{id}")
    public Benefit update(@PathVariable Long id, @Valid @RequestBody Benefit benefit) {
        return benefitService.update(id, benefit);
    }

    @DeleteMapping("/benefits/{id}")
    public void delete(@PathVariable Long id) {
        benefitService.remove(id);
    }
}
