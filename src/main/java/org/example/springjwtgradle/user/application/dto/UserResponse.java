package org.example.springjwtgradle.user.application.dto;

import org.example.springjwtgradle.employee.domain.Employee;

import java.util.UUID;

public record UserResponse (UUID publicId, Employee employee) {
}
