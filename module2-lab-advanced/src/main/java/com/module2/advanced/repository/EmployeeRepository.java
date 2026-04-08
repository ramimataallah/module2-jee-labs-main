package com.module2.advanced.repository;

import com.module2.advanced.entity.Employee;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    boolean existsByEmail(String email);

    @Query("SELECT e FROM Employee e JOIN e.department d WHERE d.id = :departmentId")
    Page<Employee> findByDepartmentId(@Param("departmentId") Long departmentId, Pageable pageable);

    @Query("SELECT e FROM Employee e WHERE e.salary >= :minSalary")
    Page<Employee> findBySalaryGreaterThanEqual(@Param("minSalary") Double minSalary, Pageable pageable);
}
