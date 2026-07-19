package com.api.springboot.springmvc.app.services;

import com.api.springboot.springmvc.app.entities.Employee;

import java.util.List;
import java.util.Map;

public interface EmployeeService {
    List<Employee> listAll();
    Employee getById(Long id);
    Employee create(Employee employee);
    Employee update(Long id, Employee datosNuevos);
    void remove(Long id);
    public Map<String, Object> getLocation(Long id);
}
