package com.employee.performance.management.employeeperformancemanagement.service;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

import com.employee.performance.management.employeeperformancemanagement.EmployeeServiceMapper;
import com.employee.performance.management.employeeperformancemanagement.dto.EmployeeDetailsDto;
import com.employee.performance.management.employeeperformancemanagement.entity.Employee;
import com.employee.performance.management.employeeperformancemanagement.entity.PerformanceReview;
import com.employee.performance.management.employeeperformancemanagement.exception.NoEmployeeFoundException;
import com.employee.performance.management.employeeperformancemanagement.repositories.EmployeeRepository;
import com.employee.performance.management.employeeperformancemanagement.repositories.PerformanceReviewRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.InjectMocks;
import org.mockito.MockitoAnnotations;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;


class EmployeeServiceImplTest {

    @Mock
    private EmployeeRepository employeeRepo;

    @Mock
    private PerformanceReviewRepository reviewRepository;

    @Mock
    private EmployeeServiceMapper employeeServiceMapper;

    @InjectMocks
    private EmployeeServiceImpl employeeService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    @DisplayName("Given reviewDate departments and projects, getEmployeesBasedOnFilterData_shouldReturnMappedDtos called, then return list of employee details")
    void getEmployeesBasedOnFilterData_shouldReturnMappedDtos() {
        // Given
        Integer score = 90;
        LocalDate reviewDate = LocalDate.of(2025, 8, 1);
        List<String> departments = List.of("IT", "HR");
        List<String> projects = List.of("ProjectA");

        Employee emp1 = new Employee();
        Employee emp2 = new Employee();
        List<Employee> employees = Arrays.asList(emp1, emp2);

        EmployeeDetailsDto dto1 = new EmployeeDetailsDto();
        EmployeeDetailsDto dto2 = new EmployeeDetailsDto();

        when(employeeRepo.findAll(any(Specification.class))).thenReturn(employees);
        when(employeeServiceMapper.mapEmployeeToDto(emp1)).thenReturn(dto1);
        when(employeeServiceMapper.mapEmployeeToDto(emp2)).thenReturn(dto2);

        // When
        List<EmployeeDetailsDto> result = employeeService.getEmployeesBasedOnFilterData(
                score, reviewDate, departments, projects
        );

        // Then
        assertThat(result).containsExactly(dto1, dto2);
        verify(employeeRepo).findAll(any(Specification.class));
        verify(employeeServiceMapper, times(2)).mapEmployeeToDto(any(Employee.class));
    }

    @Test
    @DisplayName("Given correct id, getEmployeeDetailsById called, then return employee details")
    void getEmployeeDetailsById_shouldReturnMappedDto() {
        // Given
        Long employeeId = 1L;
        Employee employee = new Employee();
        List<PerformanceReview> reviews = Arrays.asList(new PerformanceReview(), new PerformanceReview());

        EmployeeDetailsDto dto = new EmployeeDetailsDto();

        when(employeeRepo.findWithDepartmentAndProjectsById(employeeId)).thenReturn(Optional.of(employee));
        when(reviewRepository.findTop3ByEmployeeIdOrderByReviewDateDesc(employeeId)).thenReturn(reviews);
        when(employeeServiceMapper.mapEmployeeToDtoWithLast3Reviews(employee, reviews)).thenReturn(dto);

        // When
        EmployeeDetailsDto result = employeeService.getEmployeeDetailsById(employeeId);

        // Then
        assertThat(result).isEqualTo(dto);
        verify(employeeRepo).findWithDepartmentAndProjectsById(employeeId);
        verify(reviewRepository).findTop3ByEmployeeIdOrderByReviewDateDesc(employeeId);
        verify(employeeServiceMapper).mapEmployeeToDtoWithLast3Reviews(employee, reviews);
    }

    @Test
    @DisplayName("Given wrong id, getEmployeeDetailsById called, then return no employee found")
    void getEmployeeDetailsById_shouldThrowIfNotFound() {
        // Given
        Long employeeId = 99L;
        when(employeeRepo.findWithDepartmentAndProjectsById(employeeId)).thenReturn(Optional.empty());

        // When & Then
        assertThrows(NoEmployeeFoundException.class, () -> employeeService.getEmployeeDetailsById(employeeId));
        verify(employeeRepo).findWithDepartmentAndProjectsById(employeeId);
        verifyNoInteractions(reviewRepository);
        verifyNoInteractions(employeeServiceMapper);
    }
}