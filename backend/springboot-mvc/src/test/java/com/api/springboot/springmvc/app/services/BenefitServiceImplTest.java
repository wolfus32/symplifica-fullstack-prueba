package com.api.springboot.springmvc.app.services;

import com.api.springboot.springmvc.app.entities.Benefit;
import com.api.springboot.springmvc.app.entities.Employee;
import com.api.springboot.springmvc.app.repositories.BenefitRepository;
import com.api.springboot.springmvc.app.repositories.EmployeeRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BenefitServiceImplTest {

    @Mock
    private BenefitRepository benefitRepository;

    @Mock
    private EmployeeRepository employeeRepository;

    @InjectMocks
    private BenefitServiceImpl benefitService;

    @Test
    void shouldReturnBenefitsForEmployee() {
        Benefit benefit1 = new Benefit("Transporte", 20000f, null);
        Benefit benefit2 = new Benefit("Seguro medico", 150000f, null);

        when(benefitRepository.findByEmployeeId(1L)).thenReturn(List.of(benefit1, benefit2));

        List<Benefit> result = benefitService.listEmployees(1L);

        assertThat(result).hasSize(2);
        assertThat(result).contains(benefit1, benefit2);
    }

    @Test
    void shouldLinkBenefitToEmployeeWhenEmployeeExists() {
        Employee employee = new Employee();
        employee.setId(1L);
        employee.setName("Juan Camilo");

        Benefit newBenefit = new Benefit("Transporte", 20000f, null);

        when(employeeRepository.findById(1L)).thenReturn(Optional.of(employee));
        when(benefitRepository.save(any(Benefit.class))).thenAnswer(inv -> inv.getArgument(0));

        Benefit result = benefitService.create(1L, newBenefit);

        assertThat(result.getEmployee()).isEqualTo(employee);
        assertThat(result.getBenefit_name()).isEqualTo("Transporte");
        verify(benefitRepository).save(newBenefit);
    }

    @Test
    void shouldThrowWhenEmployeeNotFound() {
        when(employeeRepository.findById(99L)).thenReturn(Optional.empty());

        Benefit newBenefit = new Benefit("Transporte", 20000f, null);

        assertThatThrownBy(() -> benefitService.create(99L, newBenefit))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Empleado no encontrado");

        verify(benefitRepository, never()).save(any(Benefit.class));
    }

    @Test
    void shouldUpdateNameAndAmount() {
        Benefit existing = new Benefit("Old Name", 1000f, null);
        existing.setId(1L);

        Benefit newData = new Benefit("New Name", 2000f, null);

        when(benefitRepository.findById(1L)).thenReturn(Optional.of(existing));
        when(benefitRepository.save(any(Benefit.class))).thenAnswer(inv -> inv.getArgument(0));

        Benefit result = benefitService.update(1L, newData);

        assertThat(result.getBenefit_name()).isEqualTo("New Name");
        assertThat(result.getAmount()).isEqualTo(2000f);
    }

    @Test
    void shouldThrowWhenUpdatingNonExistentBenefit() {
        when(benefitRepository.findById(99L)).thenReturn(Optional.empty());

        Benefit newData = new Benefit("New Name", 2000f, null);

        assertThatThrownBy(() -> benefitService.update(99L, newData))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Beneficio no encontrado");
    }

    @Test
    void shouldDeleteWhenBenefitExists() {
        when(benefitRepository.existsById(1L)).thenReturn(true);

        benefitService.remove(1L);

        verify(benefitRepository, times(1)).deleteById(1L);
    }

    @Test
    void shouldThrowAndNotDeleteWhenBenefitNotFound() {
        when(benefitRepository.existsById(99L)).thenReturn(false);

        assertThatThrownBy(() -> benefitService.remove(99L))
                .isInstanceOf(RuntimeException.class)
                .hasMessageContaining("Beneficio no encontrado");

        verify(benefitRepository, never()).deleteById(anyLong());
    }
}
