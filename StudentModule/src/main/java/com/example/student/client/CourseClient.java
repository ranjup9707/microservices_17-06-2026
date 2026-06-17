package com.example.student.client;

import com.example.student.dto.APIResponse;
import com.example.student.dto.CourseResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "COURSE-SERVICE")
public interface CourseClient {

    @GetMapping("/courses/{id}")
    APIResponse<CourseResponseDTO> getCourse(@PathVariable Integer id);
}
