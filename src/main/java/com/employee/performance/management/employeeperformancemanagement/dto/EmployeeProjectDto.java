package com.employee.performance.management.employeeperformancemanagement.dto;

import com.employee.performance.management.employeeperformancemanagement.entity.EmployeeProjectId;
import lombok.Data;

import java.time.LocalDate;
@Data
public class EmployeeProjectDto {
    private EmployeeProjectId id;
    private EmployeeDetailsDto employee;
    private ProjectDto project;
    private LocalDate assignedDate;
    private String role;
}
