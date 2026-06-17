package com.example.student.service;

import com.example.student.client.CourseClient;
import com.example.student.dto.*;
import com.example.student.entity.Student;
import com.example.student.exception.StudentNotFoundException;
import com.example.student.repository.StudentRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.timelimiter.annotation.TimeLimiter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.TimeoutException;

@Service
@RequiredArgsConstructor
@Slf4j
public class StudentServiceImpl implements  StudentService
{
    private final StudentRepository studentRepository;
    private final RestTemplate restTemplate;
    private final WebClient.Builder webClientBuilder;
    private final CourseClient courseClient;
    private final CourseRetryImpl courseRetry;

    @Override
    public StudentResponseDTO createStudent(StudentRequestDTO studentRequestDTO)
    {
        Student student = Student.builder().name(studentRequestDTO.getName())
                .age(studentRequestDTO.getAge()).email(studentRequestDTO.getEmail()).build();
        Student savedStud = studentRepository.save(student);
        return mapToDto(savedStud);
    }

    @Override
    public StudentResponseDTO getStudentById(Integer id)
    {
        Student stud = studentRepository.findById(id).orElseThrow(() ->
                new StudentNotFoundException("Student not found for id: " + id));
        return mapToDto(stud);
    }

    @Override
    public List<StudentResponseDTO> getAllStudents()
    {
        return studentRepository.findAll().stream().map(this::mapToDto).toList();
    }

    @Override
    public StudentResponseDTO updateStudent(Integer id, StudentRequestDTO studentRequestDTO)
    {
        Student student = studentRepository.findById(id).orElseThrow(() ->
                new StudentNotFoundException("Student with id " + id + " not found"));
        student.setName(studentRequestDTO.getName());
        student.setAge(studentRequestDTO.getAge());
        student.setEmail(studentRequestDTO.getEmail());
        Student updatedStudent = studentRepository.save(student);
        return mapToDto(updatedStudent);
    }

    @Override
    public void deleteStudent(Integer id) {
        studentRepository.deleteById(id);
    }

    @Override
    public Page<StudentResponseDTO> getAllStudDetails(Pageable pageable){
        Page<Student> student = studentRepository.findAll(pageable);
        return student.map(this::mapToDto);
    }

    @Override
    @CircuitBreaker(name = "courseService", fallbackMethod = "courseFallback")
    public CompletableFuture<StudentCourseResponseDTO> getStudentWithCourseDetails(Integer studId, Integer courseId) {
        return courseRetry.retryCourseService(studId, courseId);
    }

    // Method signature should be same as of original method
    public CompletableFuture<StudentCourseResponseDTO> courseFallback(Integer studId, Integer courseId, Throwable ex){
        String reason = "";
        log.error("Exception type: {}, Exception message: {}", ex.getClass().getSimpleName(), ex.getMessage());
        if(ex instanceof java.util.concurrent.TimeoutException){
            reason = "Course Service Timeout";
        }
        else if(ex instanceof io.github.resilience4j.ratelimiter.RequestNotPermitted){
            reason = "Rate limit exceeded";
        }
        else if(ex instanceof io.github.resilience4j.circuitbreaker.CallNotPermittedException){
            reason = "Circuit Breaker is OPEN";
        }
        else {
            reason = "Course Service temporarily unavailable";
        }
        Student student = studentRepository.findById(studId).orElseThrow(() ->
                new StudentNotFoundException("Student not found for id " + studId));
        StudentCourseResponseDTO response = StudentCourseResponseDTO.builder().name(student.getName()).age(student.getAge())
                .email(student.getEmail()).message(reason).course(null).build();
        return CompletableFuture.completedFuture(response);
    }

    private StudentResponseDTO mapToDto(Student savedStud) {
        return StudentResponseDTO.builder()
                .id(savedStud.getId())
                .name(savedStud.getName())
                .age(savedStud.getAge())
                .email(savedStud.getEmail()).build();
    }
}
