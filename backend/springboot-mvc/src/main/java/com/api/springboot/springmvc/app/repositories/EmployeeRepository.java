package com.api.springboot.springmvc.app.repositories;

import com.api.springboot.springmvc.app.entities.Employee;
import org.springframework.data.repository.CrudRepository;

public interface EmployeeRepository extends CrudRepository<Employee, Long> {
}
