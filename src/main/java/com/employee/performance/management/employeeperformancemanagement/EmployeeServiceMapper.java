package com.employee.performance.management.employeeperformancemanagement;

import com.employee.performance.management.employeeperformancemanagement.dto.DepartmentDto;
import com.employee.performance.management.employeeperformancemanagement.dto.EmployeeDetailsDto;
import com.employee.performance.management.employeeperformancemanagement.dto.PerformanceReviewDto;
import com.employee.performance.management.employeeperformancemanagement.dto.ProjectDto;
import com.employee.performance.management.employeeperformancemanagement.entity.Employee;
import com.employee.performance.management.employeeperformancemanagement.entity.PerformanceReview;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class EmployeeServiceMapper {

    public EmployeeDetailsDto mapEmployeeToDtoWithLast3Reviews(Employee employee, List<PerformanceReview> reviews) {
        return new EmployeeDetailsDto(
                employee.getId(),
                employee.getName(),
                employee.getEmail(),
                new DepartmentDto(
                        employee.getDepartment().getName(),
                        employee.getDepartment().getBudget()
                ),
                employee.getDateOfJoining(),
                employee.getSalary(),
                reviews.stream()
                        .sorted(Comparator.comparing(PerformanceReview::getReviewDate).reversed())
                        .map(r -> new PerformanceReviewDto(r.getReviewDate(), r.getScore(), r.getReviewComments()))
                        .collect(Collectors.toList())
                ,
                employee.getEmployeeProjects().stream().map(e -> new ProjectDto(e.getProject().getName(),
                                e.getProject().getStartDate(),
                                e.getProject().getEndDate()
                        )
                ).toList()
        );
    }


    public EmployeeDetailsDto mapEmployeeToDto(Employee employee) {
        return new EmployeeDetailsDto(
                employee.getId(),
                employee.getName(),
                employee.getEmail(),
                new DepartmentDto(
                        employee.getDepartment().getName(),
                        employee.getDepartment().getBudget()
                ),
                employee.getDateOfJoining(),
                employee.getSalary(),
                employee.getReviews().stream()
                        .sorted(Comparator.comparing(PerformanceReview::getReviewDate).reversed())
                        .limit(3)
                        .map(r -> new PerformanceReviewDto(r.getReviewDate(), r.getScore(), r.getReviewComments()))
                        .collect(Collectors.toList())
                ,
                employee.getEmployeeProjects().stream().map(e -> new ProjectDto(e.getProject().getName(),
                                e.getProject().getStartDate(),
                                e.getProject().getEndDate()
                        )
                ).toList()
        );
    }
}
