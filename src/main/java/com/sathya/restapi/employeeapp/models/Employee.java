package com.sathya.restapi.employeeapp.models;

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
	private Long id;

	@NotBlank(message = "Name is mandatory")   // cannot be null/empty/blank
	@Size(min = 2, max = 20, message = "Name should be between 2 and 20 characters")
	private String name;

	@NotNull(message = "Salary is required")
	@Positive(message = "Salary must be greater than 0")
	private Double salary;

	@NotBlank(message = "Department is required")
	@Size(min = 2, max = 30, message = "Department should be between 2 and 30 characters")
	private String dept;

	@NotBlank(message = "Gender is required")
	@Pattern(regexp = "^(Male|Female|Other)$", message = "Gender must be Male, Female, or Other")
	private String gender;
}


//
//Explanation of validations:
//
//@NotBlank → Ensures string is not null, empty, or whitespace.
//
//@Size → Limits string length.
//
//@NotNull → Ensures a value is present (useful for numbers).
//
//@Positive → Ensures salary is greater than 0.
//
//@Pattern → Restricts gender values to only "Male", "Female", or "Other"