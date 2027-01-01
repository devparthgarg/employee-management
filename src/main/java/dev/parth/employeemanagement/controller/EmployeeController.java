package dev.parth.employeemanagement.controller;

import dev.parth.employeemanagement.model.Employee;
import dev.parth.employeemanagement.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    // Constructor Injection
    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    // 1. CREATE EMPLOYEE
    @PostMapping
    public Employee createEmp(@RequestBody @Valid Employee emp) {

        return employeeService.createEmployee(emp);
    }

    // 2. READ SPECIFIC EMPLOYEE
    @GetMapping("/{id}")
    public Employee getEmployeeDetails(
            @RequestHeader(name = "auth-token") String authToken,
            @PathVariable int id) {

        return employeeService.getEmployeeById(id);
    }

    // 3. READ ALL EMPLOYEES
    @GetMapping
    public List<Employee> getEmployees() {

        return employeeService.getAllEmployees();
    }

    // 4. UPDATE EMPLOYEE
    @PutMapping("/{id}")
    public Employee updateDetails(
            @PathVariable int id,
            @RequestBody @Valid Employee updatedEmp) {

        return employeeService.updateEmployee(id, updatedEmp);
    }

    // 5. DELETE EMPLOYEE
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable int id) {

        return employeeService.deleteEmployee(id);
    }
}

