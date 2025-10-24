package com.challenge.api.controller;

import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeImpl;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/v1/employee")
public class EmployeeController {

    // memory list to store employees
    private final List<Employee> employees = new ArrayList<>();

    // sample employees
    public EmployeeController() {
        employees.add(new EmployeeImpl(
                UUID.randomUUID(), "Ahri", "Orb", 70000, 27, "Mid", "ahri@reliaquest.com", Instant.now()));

        employees.add(new EmployeeImpl(
                UUID.randomUUID(), "Yasuo", "Windwall", 65000, 30, "Top", "yasuo@reliaquest.com", Instant.now()));

        employees.add(new EmployeeImpl(
                UUID.randomUUID(), "Jinx", "PowPow", 72000, 25, "ADC", "jinx@reliaquest.com", Instant.now()));
    }

    // Return all employees
    @GetMapping
    public List<Employee> getAllEmployees() {
        return employees;
    }

    // Return one employee by UUID
    @GetMapping("/{uuid}")
    public Employee getEmployeeByUuid(@PathVariable UUID uuid) {
        for (Employee e : employees) {
            if (e.getUuid().equals(uuid)) {
                return e;
            }
        }
        throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found");
    }

    // Create a new employee
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Employee createEmployee(@RequestBody EmployeeImpl newEmployee) {
        newEmployee.setUuid(UUID.randomUUID());
        newEmployee.setContractHireDate(Instant.now());
        employees.add(newEmployee);
        return newEmployee;
    }
}
