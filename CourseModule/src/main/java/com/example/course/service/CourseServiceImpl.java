package com.example.course.service;

import com.example.course.dto.CourseRequestDTO;
import com.example.course.dto.CourseResponseDTO;
import com.example.course.entity.Course;
import com.example.course.exception.CourseNotFoundException;
import com.example.course.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService
{
    private final CourseRepository courseRepository;

    @Override
    public CourseResponseDTO createCourse(CourseRequestDTO courseRequestDTO) {
        Course course = Course.builder().title(courseRequestDTO.getTitle())
                .duration(courseRequestDTO.getDuration())
                .trainerName(courseRequestDTO.getTrainerName()).build();
        Course savedCourse = courseRepository.save(course);
        return mapToDto(savedCourse);
    }

    @Override
    public CourseResponseDTO getCourseById(Integer id) {
        Course course = courseRepository.findById(id).orElseThrow(() ->
                new CourseNotFoundException("Course not found for id: " + id));
        return mapToDto(course);
    }

    @Override
    public List<CourseResponseDTO> getAllCourses() {
        return courseRepository.findAll()
                .stream().map(this::mapToDto).toList();
    }

    @Override
    public CourseResponseDTO updateCourse(Integer id, CourseRequestDTO courseRequestDTO) {
        Course course = courseRepository.findById(id).orElseThrow(() ->
                new CourseNotFoundException("Course not found for id: " + id));
        course.setTitle(courseRequestDTO.getTitle());
        course.setDuration(courseRequestDTO.getDuration());
        course.setTrainerName(courseRequestDTO.getTrainerName());
        Course updatedCourse = courseRepository.save(course);
        return mapToDto(updatedCourse);
    }

    @Override
    public void deleteCourse(Integer id) {
        courseRepository.deleteById(id);
    }

    @Override
    public Page<CourseResponseDTO> getAllCourseDetails(Pageable pageable) {
        Page<Course> courseList = courseRepository.findAll(pageable);
        return courseList.map(this::mapToDto);
    }

    private CourseResponseDTO mapToDto(Course savedCourse)
    {
        return CourseResponseDTO.builder().id(savedCourse.getId())
                .title(savedCourse.getTitle()).trainerName(savedCourse.getTrainerName())
                .duration(savedCourse.getDuration()).build();
    }
}
