package com.employee.performance.management.employeeperformancemanagement.repositories;

import com.employee.performance.management.employeeperformancemanagement.entity.Employee;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long>, JpaSpecificationExecutor<Employee> {
    @EntityGraph(attributePaths = {"department", "employeeProjects.project"})
    Optional<Employee> findWithDepartmentAndProjectsById(Long id);
}
