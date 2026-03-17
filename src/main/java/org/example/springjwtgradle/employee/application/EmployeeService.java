package org.example.springjwtgradle.employee.application;

import lombok.RequiredArgsConstructor;
import org.example.springjwtgradle.employee.repository.JpaEmployeeRepository;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmployeeService {
    private final JpaEmployeeRepository jpaEmployeeRepository;


}
