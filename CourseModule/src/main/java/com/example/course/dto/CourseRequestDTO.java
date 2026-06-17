package com.example.course.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CourseRequestDTO
{
    @NotBlank(message = "Title is required")
    private String title;
    private Integer duration;
    @NotBlank(message = "Trainer name is required")
    private String trainerName;
}
