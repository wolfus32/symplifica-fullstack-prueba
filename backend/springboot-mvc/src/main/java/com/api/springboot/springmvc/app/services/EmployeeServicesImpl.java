package com.api.springboot.springmvc.app.services;

import com.api.springboot.springmvc.app.entities.Employee;
import com.api.springboot.springmvc.app.repositories.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class EmployeeServicesImpl implements EmployeeService{

    private final EmployeeRepository repository;
    private final NominatimService nominatimService;

    public EmployeeServicesImpl(EmployeeRepository repository, NominatimService nominatimService) {
        this.repository = repository;
        this.nominatimService = nominatimService;
    }

    @Override
    public List<Employee> listAll() {
        return (List<Employee>) repository.findAll();
    }

    @Override
    public Employee getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Empleado no encontrado"));
    }

    @Override
    public Employee create(Employee employee) {
        return repository.save(employee);
    }

    @Override
    public Employee update(Long id, Employee datosNuevos) {
        Employee employee = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Beneficio no encontrado con id: " + id));
        employee.setName(datosNuevos.getName());
        employee.setPosition(datosNuevos.getPosition());
        employee.setCity(datosNuevos.getCity());
        return repository.save(employee);
    }

    @Override
    public void remove(Long id) {
        repository.deleteById(id);
    }

    @Override
    public Map<String, Object> getLocation(Long id) {
        Employee employee = getById(id);
        return nominatimService.searchCoordinateByCity(employee.getCity());
    }
}
