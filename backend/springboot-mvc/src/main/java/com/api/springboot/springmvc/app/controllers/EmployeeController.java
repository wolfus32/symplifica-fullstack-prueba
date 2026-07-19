package com.api.springboot.springmvc.app.controllers;
import com.api.springboot.springmvc.app.entities.Employee;
import com.api.springboot.springmvc.app.services.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/employees")
@CrossOrigin(origins = "*")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public List<Employee> list() {
        return employeeService.listAll();
    }

    @PostMapping
    public Employee create(@Valid @RequestBody Employee employee) {
        return employeeService.create(employee);
    }

    @GetMapping("/{id}")
    public Employee getId(@PathVariable Long id) {
        return employeeService.getById(id);
    }

    @GetMapping("/{id}/location")
    public Map<String, Object> getLocation(@PathVariable Long id) {
        return employeeService.getLocation(id);
    }

    @PutMapping("/{id}")
    public Employee update(@PathVariable Long id, @Valid @RequestBody Employee employee) {
        return employeeService.update(id, employee);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        employeeService.remove(id);
    }
}
