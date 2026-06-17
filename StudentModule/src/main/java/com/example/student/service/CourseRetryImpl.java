package com.example.student.service;

import com.example.student.client.CourseClient;
import com.example.student.dto.APIResponse;
import com.example.student.dto.CourseResponseDTO;
import com.example.student.dto.StudentCourseResponseDTO;
import com.example.student.dto.StudentResponseDTO;
import com.example.student.entity.Student;
import com.example.student.exception.StudentNotFoundException;
import com.example.student.repository.StudentRepository;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import io.github.resilience4j.timelimiter.annotation.TimeLimiter;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
@Slf4j
public class CourseRetryImpl
{

    private final StudentRepository studentRepository;
    private final CourseClient courseClient;

    @Retry(name = "courseServiceRetry")
    @TimeLimiter(name = "courseServiceTimeLimiter")
    @RateLimiter(name = "courseServiceRateLimiter")
    public CompletableFuture<StudentCourseResponseDTO> retryCourseService(Integer studId, Integer courseId){
        return CompletableFuture.supplyAsync(() -> getStudentWithCourseDetails(studId, courseId));
    }

    public StudentCourseResponseDTO getStudentWithCourseDetails(Integer studId, Integer courseId) {
        log.info("Calling API");
        StudentCourseResponseDTO studentCourseResponseDTO = null;
        Student student = studentRepository.findById(studId).orElseThrow(() ->
                new StudentNotFoundException("Student not found for id " + studId));

        APIResponse<CourseResponseDTO> courseResponseDTO = courseClient.getCourse(courseId);

        studentCourseResponseDTO = StudentCourseResponseDTO.builder().name(student.getName())
                .age(student.getAge()).email(student.getEmail()).build();

        if(courseResponseDTO != null && courseResponseDTO.isSuccess()){
            studentCourseResponseDTO.setCourse(courseResponseDTO.getData());
        }
        log.info("Response received");
        return studentCourseResponseDTO;
    }
}
