package com.api.springboot.springmvc.app.services;

import com.api.springboot.springmvc.app.entities.Employee;
import com.api.springboot.springmvc.app.repositories.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EmployeeServicesImplTest {

    @Mock
    private EmployeeRepository repository;

    @Mock
    private NominatimService nominatimService;

    @InjectMocks
    private EmployeeServicesImpl employeeService;

    @Test
    void shouldReturnAllEmployees() {
        Employee employee1 = new Employee();
        employee1.setId(1L);
        employee1.setName("Juan Camilo");

        Employee employee2 = new Employee();
        employee2.setId(2L);
        employee2.setName("Ana Torres");

        when(repository.findAll()).thenReturn(List.of(employee1, employee2));

        List<Employee> result = employeeService.listAll();

        assertThat(result).hasSize(2);
        assertThat(result).contains(employee1, employee2);
    }

    @Test
    void shouldReturnEmployeeWhenIdExists() {
        Employee employee = new Employee();
        employee.setId(1L);
        employee.setName("Juan Camilo");

        when(repository.findById(1L)).thenReturn(Optional.of(employee));

        Employee result = employeeService.getById(1L);

        assertThat(result.getName()).isEqualTo("Juan Camilo");
    }

    @Test
    void shouldThrowWhenIdNotFound() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        assertThatThrownBy(() -> employeeService.getById(99L))
                .isInstanceOf(RuntimeException.class)
                .hasMessage("Empleado no encontrado");
    }

    @Test
    void shouldSaveAndReturnEmployee() {
        Employee newEmployee = new Employee();
        newEmployee.setName("Ana Torres");
        newEmployee.setCity("Bogota");

        when(repository.save(newEmployee)).thenReturn(newEmployee);

        Employee result = employeeService.create(newEmployee);

        assertThat(result.getName()).isEqualTo("Ana Torres");
        verify(repository, times(1)).save(newEmployee);
    }

    @Test
    void shouldUpdateExistingEmployee() {
        Employee existing = new Employee();
        existing.setId(1L);
        existing.setName("Old Name");
        existing.setPosition("Old Position");
        existing.setCity("Old City");

        Employee newData = new Employee();
        newData.setName("New Name");
        newData.setPosition("New Position");
        newData.setCity("New City");

        when(repository.findById(1L)).thenReturn(Optional.of(existing));
        when(repository.save(any(Employee.class))).thenAnswer(inv -> inv.getArgument(0));

        Employee result = employeeService.update(1L, newData);

        assertThat(result.getName()).isEqualTo("New Name");
        assertThat(result.getPosition()).isEqualTo("New Position");
        assertThat(result.getCity()).isEqualTo("New City");
    }

    @Test
    void shouldThrowWhenUpdatingNonExistentEmployee() {
        when(repository.findById(99L)).thenReturn(Optional.empty());

        Employee newData = new Employee();

        assertThatThrownBy(() -> employeeService.update(99L, newData))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("no encontrado");
    }

    @Test
    void shouldCallDeleteById() {
        employeeService.remove(1L);

        verify(repository, times(1)).deleteById(1L);
    }

    @Test
    void shouldQueryNominatimWithEmployeeCity() {
        Employee employee = new Employee();
        employee.setId(1L);
        employee.setCity("Medellin");

        Map<String, Object> expectedLocation = Map.of(
                "latitud", "6.25184",
                "longitud", "-75.56359"
        );

        when(repository.findById(1L)).thenReturn(Optional.of(employee));
        when(nominatimService.searchCoordinateByCity("Medellin")).thenReturn(expectedLocation);

        Map<String, Object> result = employeeService.getLocation(1L);

        assertThat(result).isEqualTo(expectedLocation);
        verify(nominatimService).searchCoordinateByCity("Medellin");
    }
}
