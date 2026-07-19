package com.api.springboot.springmvc.app.repositories;

import com.api.springboot.springmvc.app.entities.Benefit;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface BenefitRepository extends CrudRepository<Benefit, Long> {
    List<Benefit> findByEmployeeId(Long employeeId);
}
