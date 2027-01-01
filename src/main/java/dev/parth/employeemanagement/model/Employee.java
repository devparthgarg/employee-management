package dev.parth.employeemanagement.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class Employee {

    private int id;

    private String name;


    @Email(message = "Invalid email")
    private String email;

    private String mobile;
}
