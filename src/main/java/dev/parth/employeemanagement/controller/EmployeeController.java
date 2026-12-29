package dev.parth.employeemanagement.controller;

import dev.parth.employeemanagement.model.Employee;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final List<Employee> employees = new ArrayList<>();
    private int id = 1;

    // 1. CREATE EMPLOYEE
    @PostMapping
    public Employee createEmp(@RequestBody Employee emp) {

        emp.setId(id++);
        employees.add(emp);

        return emp;
    }

    // 2. READ SPECIFIC EMPLOYEE
    @GetMapping("/{id}")
    public Employee getEmployeeDetails(@PathVariable int id) {

        for (Employee emp : employees) {
            if (emp.getId() == id) {
                return emp;
            }
        }

        return null;
    }

    // 3. READ ALL EMPLOYEES
    @GetMapping
    public List<Employee> getEmployees() {

        return employees;
    }

    // 4. UPDATE EMPLOYEE
    @PutMapping("/{id}")
    public Employee updateDetails(
            @PathVariable int id,
            @RequestBody Employee updatedEmp) {

        for (Employee emp : employees) {

            if (emp.getId() == id) {

                emp.setName(updatedEmp.getName());
                emp.setMobile(updatedEmp.getMobile());
                emp.setEmail(updatedEmp.getEmail());

                return emp;
            }
        }

        return null;
    }

    // 5. DELETE EMPLOYEE
    @DeleteMapping("/{id}")
    public String deleteEmployee(@PathVariable int id) {

        boolean isRemoved = employees.removeIf(
                emp -> emp.getId() == id
        );

        if (isRemoved) {
            return "Employee deleted successfully";
        }

        return "Employee not found";
    }
}
