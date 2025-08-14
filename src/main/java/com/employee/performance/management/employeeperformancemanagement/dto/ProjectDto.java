package com.employee.performance.management.employeeperformancemanagement.dto;

import com.employee.performance.management.employeeperformancemanagement.entity.Department;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class ProjectDto {
    private String name;
    private LocalDate startDate;
    private LocalDate endDate;
}
