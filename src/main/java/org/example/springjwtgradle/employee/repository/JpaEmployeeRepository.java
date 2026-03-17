package org.example.springjwtgradle.employee.repository;

import org.example.springjwtgradle.employee.domain.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaEmployeeRepository extends JpaRepository<Employee,Long> {
}
