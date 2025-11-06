package com.lms.repository;

import com.lms.entity.Employee;
import org.springframework.data.repository.CrudRepository;

import java.util.List;
import java.util.Optional;

public interface EmployeeRepository extends CrudRepository<Employee, Long> {
    Optional<Employee> findByEmail(String email);
    Optional<Employee> findByIdNumber(String idNumber);
    List<Employee> findByManagerId(Long managerId);

}
