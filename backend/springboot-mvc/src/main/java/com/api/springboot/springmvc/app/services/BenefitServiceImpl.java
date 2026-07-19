package com.api.springboot.springmvc.app.services;

import com.api.springboot.springmvc.app.entities.Benefit;
import com.api.springboot.springmvc.app.entities.Employee;
import com.api.springboot.springmvc.app.repositories.BenefitRepository;
import com.api.springboot.springmvc.app.repositories.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BenefitServiceImpl implements BenefitService {

    private final BenefitRepository benefitRepository;
    private final EmployeeRepository employeeRepository;

    public BenefitServiceImpl(BenefitRepository benefitRepository, EmployeeRepository employeeRepository) {
        this.benefitRepository = benefitRepository;
        this.employeeRepository = employeeRepository;
    }

    @Override
    public List<Benefit> listEmployees(Long employeeId) {
        return benefitRepository.findByEmployeeId(employeeId);
    }

    @Override
    public Benefit create(Long employeeId, Benefit benefit) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado con id: " + employeeId));
        benefit.setEmployee(employee);
        return benefitRepository.save(benefit);
    }

    @Override
    public Benefit update(Long id, Benefit newData) {
        Benefit benefit = benefitRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Beneficio no encontrado con id: " + id));
        benefit.setBenefit_name(newData.getBenefit_name());
        benefit.setAmount(newData.getAmount());
        return benefitRepository.save(benefit);
    }

    @Override
    public void remove(Long id) {
        if (!benefitRepository.existsById(id)) {
            throw new RuntimeException("Beneficio no encontrado con id: " + id);
        }
        benefitRepository.deleteById(id);
    }

}
