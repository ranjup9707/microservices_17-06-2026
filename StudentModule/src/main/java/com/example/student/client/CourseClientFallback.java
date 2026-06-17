package com.example.student.client;

import com.example.student.dto.APIResponse;
import com.example.student.dto.CourseResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class CourseClientFallback implements  CourseClient{
    @Override
    public APIResponse<CourseResponseDTO> getCourse(Integer id) {
        return APIResponse.<CourseResponseDTO>builder().success(false)
                .message("Course Service is down").build();
    }
}
