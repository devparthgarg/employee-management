package dev.parth.employeemanagement.service;

import dev.parth.employeemanagement.exception.EmployeeNotFoundException;
import dev.parth.employeemanagement.model.Employee;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class EmployeeService {

    private final List<Employee> employees = new ArrayList<>();
    private int id = 1;

    // 1. CREATE EMPLOYEE
    public Employee createEmployee(Employee emp) {

        emp.setId(id++);
        employees.add(emp);

        return emp;
    }

    // 2. READ SPECIFIC EMPLOYEE
    public Employee getEmployeeById(int id) {

        for (Employee emp : employees) {

            if (emp.getId() == id) {
                return emp;
            }
        }

        throw new EmployeeNotFoundException("Employee not found with id: " + id);
    }

    // 3. READ ALL EMPLOYEES
    public List<Employee> getAllEmployees() {

        return employees;
    }

    // 4. UPDATE EMPLOYEE
    public Employee updateEmployee(int id, Employee updatedEmp) {

        Employee existingEmp = getEmployeeById(id);

        existingEmp.setName(updatedEmp.getName());
        existingEmp.setMobile(updatedEmp.getMobile());
        existingEmp.setEmail(updatedEmp.getEmail());

        return existingEmp;
    }

    // 5. DELETE EMPLOYEE
    public String deleteEmployee(int id) {

        Employee existingEmp = getEmployeeById(id);

        employees.remove(existingEmp);

        return "Employee deleted successfully";
    }
}
