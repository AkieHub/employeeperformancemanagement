package com.employee.performance.management.employeeperformancemanagement.dto;

import com.employee.performance.management.employeeperformancemanagement.entity.Employee;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class PerformanceReviewDto {
    private LocalDate reviewDate;
    private Integer score;
    private String reviewComments;
}