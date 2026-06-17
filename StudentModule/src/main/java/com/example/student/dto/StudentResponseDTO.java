package com.example.student.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class StudentResponseDTO
{
    private Integer id;
    private String name;
    private Integer age;
    private String email;
}
