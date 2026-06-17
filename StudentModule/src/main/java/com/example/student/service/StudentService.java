package com.example.student.service;

import com.example.student.dto.StudentCourseResponseDTO;
import com.example.student.dto.StudentRequestDTO;
import com.example.student.dto.StudentResponseDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public interface StudentService
{
    StudentResponseDTO createStudent(StudentRequestDTO studentRequestDTO);

    StudentResponseDTO getStudentById(Integer id);

    List<StudentResponseDTO> getAllStudents();

    StudentResponseDTO updateStudent(Integer id, StudentRequestDTO studentRequestDTO);

    void deleteStudent(Integer id);

    Page<StudentResponseDTO> getAllStudDetails(Pageable pageable);

    CompletableFuture<StudentCourseResponseDTO> getStudentWithCourseDetails(Integer studId, Integer courseId);
}
