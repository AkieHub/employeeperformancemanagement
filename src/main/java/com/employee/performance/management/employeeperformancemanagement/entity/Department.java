package com.employee.performance.management.employeeperformancemanagement.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;

import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Table(name = "department")
@Getter
@Setter
@Entity
public class Department {
    @Id
    @GeneratedValue
    private Long id;
    private String name;
    private BigDecimal budget;
}
