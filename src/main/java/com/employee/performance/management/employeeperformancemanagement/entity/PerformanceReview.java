package com.employee.performance.management.employeeperformancemanagement.entity;

import jakarta.persistence.JoinColumn;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Column;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.FetchType;


import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;


@Table(name = "performance_review")
@Getter
@Setter
@Entity
public class PerformanceReview {
    @Id
    @GeneratedValue
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "employee_id", nullable = false)
    private Employee employee;
    private LocalDate reviewDate;
    private Integer score;
    @Column(length = 2000)
    private String reviewComments;
}
