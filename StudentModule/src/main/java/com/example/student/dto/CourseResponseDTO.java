package com.example.student.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CourseResponseDTO {

    private Integer id;
    private String title;
    private Integer duration;
    private String trainerName;
    private String portNumber;
}
