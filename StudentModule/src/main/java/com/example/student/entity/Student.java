package com.example.student.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tbl_students")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Student
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String name;

    private Integer age;

    @Column(nullable = true)
    private String email;
}
