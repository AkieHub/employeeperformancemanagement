package com.employee.performance.management.employeeperformancemanagement.controller;

import com.employee.performance.management.employeeperformancemanagement.dto.EmployeeDetailsDto;
import com.employee.performance.management.employeeperformancemanagement.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/employees")
@CrossOrigin
public class EmployeeController {

    private final EmployeeService employeeService;

    @Autowired
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public ResponseEntity<List<EmployeeDetailsDto>> getEmployees(
            @RequestParam(required = false) Integer score,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate reviewDate,
            @RequestParam(required = false) List<String> departments,
            @RequestParam(required = false) List<String> projects
    ) {
        return new ResponseEntity<>(employeeService.getEmployeesBasedOnFilterData(score, reviewDate, departments, projects),HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeDetailsDto> getEmployeeDetails(@PathVariable Long id) {
        return new ResponseEntity<>(employeeService.getEmployeeDetailsById(id), HttpStatus.OK);
    }
}