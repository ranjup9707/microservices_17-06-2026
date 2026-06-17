package com.example.course.controller;

import com.example.course.dto.APIResponse;
import com.example.course.dto.CourseRequestDTO;
import com.example.course.dto.CourseResponseDTO;
import com.example.course.service.CourseService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
@RequiredArgsConstructor
@Slf4j
public class CourseController {

    private final CourseService courseService;

    @Value("${server.port}")
    private String portNumber;

    @PostMapping
    public APIResponse<CourseResponseDTO> saveCourse(@Valid @RequestBody CourseRequestDTO courseRequestDTO){
        return APIResponse.<CourseResponseDTO>builder().success(true).message("Course created successfully")
                .data(courseService.createCourse(courseRequestDTO)).build();
    }

    @GetMapping
    public APIResponse<List<CourseResponseDTO>> getAllCourses(){
        return APIResponse.<List<CourseResponseDTO>>builder().success(true).message("Retrieve all the course")
                .data(courseService.getAllCourses()).build();
    }

    @GetMapping("/{id}")
    public APIResponse<CourseResponseDTO> getCourseById(@PathVariable Integer id) throws InterruptedException {
        log.info("API called");
        Thread.sleep(10000);
        CourseResponseDTO courseResponse = courseService.getCourseById(id);
        courseResponse.setPortNumber(portNumber);
        return APIResponse.<CourseResponseDTO>builder().success(true).message("Retrieve the course")
                .data(courseResponse).build();
    }

    @PutMapping("/{id}")
    public APIResponse<CourseResponseDTO> updateCourse(@PathVariable Integer id,
                                                       @RequestBody CourseRequestDTO courseRequestDTO){
        return APIResponse.<CourseResponseDTO>builder().success(true).message("Updated the course successfully")
                .data(courseService.updateCourse(id, courseRequestDTO)).build();
    }

    @DeleteMapping("/{id}")
    public APIResponse<String> deleteCourseById(@PathVariable Integer id){
        courseService.deleteCourse(id);
        return APIResponse.<String>builder().success(true).message("Deleted course")
                .build();
    }

    @GetMapping("/page")
    public APIResponse<Page<CourseResponseDTO>> getAllCourseDetails(@RequestParam int page, @RequestParam int size){
        Pageable pageable = PageRequest.of(page, size);
        return APIResponse.<Page<CourseResponseDTO>>builder().success(true).message("Retrieved course details")
                .data(courseService.getAllCourseDetails(pageable)).build();
    }
}
