package com.employee.performance.management.employeeperformancemanagement.specification;

import com.employee.performance.management.employeeperformancemanagement.entity.*;
import jakarta.persistence.criteria.*;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.ObjectUtils;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class EmployeeSpecifications {

    public static Specification<Employee> hasPerformanceScoreOnDate(Integer score, LocalDate reviewDate) {
        return (root, query, cb) -> {
            if (ObjectUtils.isEmpty(score) || ObjectUtils.isEmpty(reviewDate)) {
                return cb.conjunction();
            }
            query.distinct(true);
            Join<Employee, PerformanceReview> join = root.join("reviews", JoinType.LEFT);
            return cb.and(
                    cb.equal(join.get("score"), score),
                    cb.equal(join.get("reviewDate"), reviewDate)
            );
        };
    }

    public static Specification<Employee> departmentNameContains(List<String> departments) {
        return (root, query, cb) -> {
            if (ObjectUtils.isEmpty(departments)) {
                return cb.conjunction();
            }
            query.distinct(true);
            Join<Employee, Department> join = root.join("department", JoinType.LEFT);
            List<Predicate> predicates = departments.stream()
                    .map(d -> cb.like(cb.lower(join.get("name")), "%" + d.toLowerCase() + "%")).toList();
            return cb.or(predicates.toArray(new Predicate[0]));
        };
    }

    public static Specification<Employee> projectNameContains(List<String> projects) {
        return (root, query, cb) -> {
            if (ObjectUtils.isEmpty(projects)) {
                return cb.conjunction();
            }
            query.distinct(true);
            Join<Employee, EmployeeProject> epJoin = root.join("employeeProjects", JoinType.LEFT);
            Join<EmployeeProject, Project> projectJoin = epJoin.join("project", JoinType.LEFT);
            return cb.or(projects.stream()
                    .map(p -> cb.like(cb.lower(projectJoin.get("name")), "%" + p.toLowerCase() + "%")).toArray(Predicate[]::new));
        };
    }
}
