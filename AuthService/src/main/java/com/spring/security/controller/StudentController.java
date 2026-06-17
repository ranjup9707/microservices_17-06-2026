package com.spring.security.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class StudentController
{
    @GetMapping("/student")
    @PreAuthorize("hasAnyRole('USER','ADMIN')")
    public String getStudent(){
        return "Student data received";
    }

    @DeleteMapping("/student/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public String deleteStudent(@PathVariable String id){
        return "Student deleted";
    }

    @GetMapping("/test/string")
    public String getString(){
        return "Hello World";
    }
}
