package com.Sathya.RestApi.Models;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    @NotBlank(message = "Name is mandatory")
    @Size(min = 2, max = 50, message = "Name must be between 2 and 50 characters")
    private String name;

    @NotNull(message = "Salary is required")
    @DecimalMin(value = "1000.0", message = "Salary must be at least 1000")
    @DecimalMax(value = "1000000.0", message = "Salary must be less than 1,000,000")
    private Double salary;

    @NotBlank(message = "Department is mandatory")
    @Pattern(regexp = "HR|IT|Finance|Sales", message = "Department must be one of HR, IT, Finance, Sales")
    private String dept;

    @NotBlank(message = "Gender is mandatory")
    @Pattern(regexp = "Male|Female|Other", message = "Gender must be Male, Female, or Other")
    private String gender;
}