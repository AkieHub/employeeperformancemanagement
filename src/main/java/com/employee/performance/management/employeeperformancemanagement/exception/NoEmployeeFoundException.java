package com.employee.performance.management.employeeperformancemanagement.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(code = HttpStatus.CONFLICT,reason = "Employee not present in our record")
public class NoEmployeeFoundException extends RuntimeException{
}
