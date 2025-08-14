package com.employee.performance.management.employeeperformancemanagement.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigDecimal;
@Data
@AllArgsConstructor
public class DepartmentDto {
    private String name;
    private BigDecimal budget;
}
