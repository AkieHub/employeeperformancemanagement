package com.employee.performance.management.employeeperformancemanagement.service;

import com.employee.performance.management.employeeperformancemanagement.dto.EmployeeDetailsDto;
import com.employee.performance.management.employeeperformancemanagement.entity.Employee;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
public interface EmployeeService {
    List<EmployeeDetailsDto> getEmployeesBasedOnFilterData(Integer score, LocalDate reviewDate, List<String> departments, List<String> projects);
    EmployeeDetailsDto getEmployeeDetailsById(Long id);
}
