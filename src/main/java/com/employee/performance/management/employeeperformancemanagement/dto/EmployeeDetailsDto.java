package com.employee.performance.management.employeeperformancemanagement.dto;

import com.employee.performance.management.employeeperformancemanagement.entity.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
@Data
@AllArgsConstructor
public class EmployeeDetailsDto {
    private Long id;
    private String name;
    private String email;
    private DepartmentDto department;
    private LocalDate dateOfJoining;
    private BigDecimal salary;
    private List<PerformanceReviewDto> reviews;
    private List<ProjectDto> projects;

    public EmployeeDetailsDto() {

    }
}
