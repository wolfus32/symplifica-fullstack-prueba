package com.api.springboot.springmvc.app.services;

import com.api.springboot.springmvc.app.entities.Benefit;

import java.util.List;

public interface BenefitService {

    List<Benefit> listEmployees(Long employeeId);
    Benefit create(Long employeeId, Benefit benefit);
    Benefit update(Long id, Benefit newData);
    void remove(Long id);
}
