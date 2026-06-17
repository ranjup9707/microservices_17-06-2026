package com.example.course.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class CourseResponseDTO
{
    private Integer id;
    private String title;
    private Integer duration;
    private String trainerName;
    private String portNumber;
}
