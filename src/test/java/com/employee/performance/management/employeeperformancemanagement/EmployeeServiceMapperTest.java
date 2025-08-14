package com.employee.performance.management.employeeperformancemanagement;

import com.employee.performance.management.employeeperformancemanagement.entity.Project;
import com.employee.performance.management.employeeperformancemanagement.entity.Department;
import com.employee.performance.management.employeeperformancemanagement.entity.Employee;
import com.employee.performance.management.employeeperformancemanagement.entity.EmployeeProject;
import com.employee.performance.management.employeeperformancemanagement.entity.PerformanceReview;
import org.junit.jupiter.api.BeforeEach;
import com.employee.performance.management.employeeperformancemanagement.dto.EmployeeDetailsDto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class EmployeeServiceMapperTest {

    private EmployeeServiceMapper mapper;

    @BeforeEach
    void setUp() {
        mapper = new EmployeeServiceMapper();
    }

    @Test
    @DisplayName("Given employee entity, MapEmployeeToDtoWithLast3Reviews called, then return list of employee details")
    void testMapEmployeeToDtoWithLast3Reviews() {
        // Arrange
        Department dept = new Department();
        dept.setName("IT");
        dept.setBudget(BigDecimal.valueOf(50000));

        Employee employee = new Employee();
        employee.setId(1L);
        employee.setName("John Doe");
        employee.setEmail("john@example.com");
        employee.setDepartment(dept);
        employee.setDateOfJoining(LocalDate.of(2020, 1, 1));
        employee.setSalary(BigDecimal.valueOf(75000));

        Project project = new Project();
        project.setName("Project Alpha");
        project.setStartDate(LocalDate.of(2023, 1, 1));
        project.setEndDate(LocalDate.of(2023, 6, 30));

        EmployeeProject empProj = new EmployeeProject();
        empProj.setProject(project);

        employee.setEmployeeProjects(List.of(empProj));

        PerformanceReview r1 = new PerformanceReview();
        r1.setReviewDate(LocalDate.of(2024, 1, 1));
        r1.setScore(90);
        r1.setReviewComments("Excellent");

        PerformanceReview r2 = new PerformanceReview();
        r2.setReviewDate(LocalDate.of(2023, 6, 1));
        r2.setScore(80);
        r2.setReviewComments("Good");

        PerformanceReview r3 = new PerformanceReview();
        r3.setReviewDate(LocalDate.of(2023, 3, 1));
        r3.setScore(70);
        r3.setReviewComments("Average");

        // Act
        EmployeeDetailsDto dto = mapper.mapEmployeeToDtoWithLast3Reviews(employee, Arrays.asList(r1, r2, r3));

        // Assert
        assertNotNull(dto);
        assertEquals(1L, dto.getId());
        assertEquals("John Doe", dto.getName());
        assertEquals("IT", dto.getDepartment().getName());
        assertEquals(3, dto.getReviews().size());
        assertEquals("Excellent", dto.getReviews().get(0).getReviewComments());
        assertEquals(1, dto.getProjects().size());
        assertEquals("Project Alpha", dto.getProjects().get(0).getName());
    }

    @Test
    @DisplayName("Given employee entity, MapEmployeeToDto called, then return employee details")
    void testMapEmployeeToDto() {
        // Arrange
        Department dept = new Department();
        dept.setName("Finance");
        dept.setBudget(BigDecimal.valueOf(60000));

        Employee employee = new Employee();
        employee.setId(2L);
        employee.setName("Jane Doe");
        employee.setEmail("jane@example.com");
        employee.setDepartment(dept);
        employee.setDateOfJoining(LocalDate.of(2021, 2, 1));
        employee.setSalary(BigDecimal.valueOf(80000));

        Project project = new Project();
        project.setName("Project Beta");
        project.setStartDate(LocalDate.of(2024, 1, 1));
        project.setEndDate(LocalDate.of(2024, 12, 31));

        EmployeeProject empProj = new EmployeeProject();
        empProj.setProject(project);

        employee.setEmployeeProjects(List.of(empProj));

        PerformanceReview r1 = new PerformanceReview();
        r1.setReviewDate(LocalDate.of(2024, 2, 1));
        r1.setScore(88);
        r1.setReviewComments("Very Good");

        PerformanceReview r2 = new PerformanceReview();
        r2.setReviewDate(LocalDate.of(2023, 5, 1));
        r2.setScore(78);
        r2.setReviewComments("Good");

        PerformanceReview r3 = new PerformanceReview();
        r3.setReviewDate(LocalDate.of(2023, 1, 1));
        r3.setScore(68);
        r3.setReviewComments("Fair");

        employee.setReviews(List.of(r1, r2, r3));

        // Act
        EmployeeDetailsDto dto = mapper.mapEmployeeToDto(employee);

        // Assert
        assertNotNull(dto);
        assertEquals(2L, dto.getId());
        assertEquals("Jane Doe", dto.getName());
        assertEquals("Finance", dto.getDepartment().getName());
        assertEquals(3, dto.getReviews().size());
        assertEquals("Very Good", dto.getReviews().get(0).getReviewComments());
        assertEquals("Project Beta", dto.getProjects().get(0).getName());
    }
}
