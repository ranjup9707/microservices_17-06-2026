package com.example.student.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentRequestDTO
{
    @NotBlank(message = "Name is required")
    private String name;
    @Min(value = 18, message = "Age should not be less than 18")
    private Integer age;
    @Email(message = "Invalid email address")
    private String email;
}
