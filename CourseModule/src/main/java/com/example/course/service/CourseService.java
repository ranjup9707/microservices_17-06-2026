package com.example.course.service;

import com.example.course.dto.CourseRequestDTO;
import com.example.course.dto.CourseResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CourseService
{
    CourseResponseDTO createCourse(CourseRequestDTO courseRequestDTO);

    CourseResponseDTO getCourseById(Integer id);

    List<CourseResponseDTO> getAllCourses();

    CourseResponseDTO updateCourse(Integer id, CourseRequestDTO courseRequestDTO);

    void deleteCourse(Integer id);

    Page<CourseResponseDTO> getAllCourseDetails(Pageable pageable);
}
