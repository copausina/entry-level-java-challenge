package com.challenge.api.service;

import com.challenge.api.dto.CreateEmployeeRequest;
import com.challenge.api.model.EmployeeImpl;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class EmployeeService {

    private final List<EmployeeImpl> mockEmployees = new ArrayList<>();

    public EmployeeService() {
        // Seed mock data (no persistence layer)
        mockEmployees.add(new EmployeeImpl(UUID.randomUUID(), "John", "Doe", 100000, 30, "Developer"));
        mockEmployees.add(new EmployeeImpl(UUID.randomUUID(), "Jane", "Smith", 120000, 35, "Manager"));
    }

    public List<EmployeeImpl> getAllEmployees() {
        // Return mock employee data, unfiltered
        return mockEmployees;
    }

    public EmployeeImpl getEmployeeByUuid(UUID uuid) {
        // Return a mock employee based on the provided UUID
        return mockEmployees.stream()
                .filter(employee -> employee.getUuid().equals(uuid))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found"));
    }

    public EmployeeImpl createEmployee(CreateEmployeeRequest requestBody) {
        // Create and return a new mock Employee based on the requestBody

        if (requestBody.getFirstName() == null || requestBody.getFirstName().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "First name is required");
        }
        if (requestBody.getLastName() == null || requestBody.getLastName().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Last name is required");
        }
        if (requestBody.getSalary() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Salary is required");
        }
        if (requestBody.getAge() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Age is required");
        }
        if (requestBody.getJobTitle() == null || requestBody.getJobTitle().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Job title is required");
        }

        EmployeeImpl e = new EmployeeImpl(
                UUID.randomUUID(),
                requestBody.getFirstName(),
                requestBody.getLastName(),
                requestBody.getSalary(),
                requestBody.getAge(),
                requestBody.getJobTitle());
        mockEmployees.add(e);
        return e;
    }
}
