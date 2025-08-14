package com.employee.performance.management.employeeperformancemanagement.service;

import com.employee.performance.management.employeeperformancemanagement.EmployeeServiceMapper;
import com.employee.performance.management.employeeperformancemanagement.dto.EmployeeDetailsDto;
import com.employee.performance.management.employeeperformancemanagement.entity.Employee;
import com.employee.performance.management.employeeperformancemanagement.entity.PerformanceReview;
import com.employee.performance.management.employeeperformancemanagement.exception.NoEmployeeFoundException;
import com.employee.performance.management.employeeperformancemanagement.repositories.EmployeeRepository;
import com.employee.performance.management.employeeperformancemanagement.repositories.PerformanceReviewRepository;
import com.employee.performance.management.employeeperformancemanagement.specification.EmployeeSpecifications;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.util.ObjectUtils;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EmployeeServiceImpl implements EmployeeService {
    private final EmployeeRepository employeeRepo;
    private final PerformanceReviewRepository reviewRepository;
    private final EmployeeServiceMapper employeeServiceMapper;

    @Autowired
    public EmployeeServiceImpl(EmployeeRepository employeeRepo, PerformanceReviewRepository reviewRepository, EmployeeServiceMapper employeeServiceMapper) {
        this.employeeRepo = employeeRepo;
        this.reviewRepository = reviewRepository;
        this.employeeServiceMapper = employeeServiceMapper;
    }

    @Override
    public List<EmployeeDetailsDto> getEmployeesBasedOnFilterData(
            Integer performanceScore,
            LocalDate reviewDate,
            List<String> departments,
            List<String> projects
    ) {
        Specification<Employee> spec = null;
        if (!ObjectUtils.isEmpty(performanceScore) && !ObjectUtils.isEmpty(reviewDate)) {
            spec = EmployeeSpecifications.hasPerformanceScoreOnDate(performanceScore, reviewDate);

            if (!ObjectUtils.isEmpty(departments)) {
                spec = Specification.allOf(spec, EmployeeSpecifications.departmentNameContains(departments));
            }
            if (!ObjectUtils.isEmpty(projects)) {
                spec = Specification.allOf(spec, EmployeeSpecifications.projectNameContains(projects));
            }
        } else {
            spec = (root, query, cb) -> cb.disjunction();
        }

        // Fetch with entity graph to avoid N+1 problem
        List<Employee> employees = employeeRepo.findAll(spec);

        return employees.stream()
                .map(employeeServiceMapper::mapEmployeeToDto)
                .collect(Collectors.toList());
    }

    @Override
    public EmployeeDetailsDto getEmployeeDetailsById(Long id) {
        Employee employee = employeeRepo.findWithDepartmentAndProjectsById(id)
                .orElseThrow(NoEmployeeFoundException::new);

        List<PerformanceReview> reviews = reviewRepository.findTop3ByEmployeeIdOrderByReviewDateDesc(id);

        return employeeServiceMapper.mapEmployeeToDtoWithLast3Reviews(employee, reviews);
    }
}
