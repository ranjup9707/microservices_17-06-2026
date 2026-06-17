package com.example.student.controller;

import com.example.student.dto.APIResponse;
import com.example.student.dto.StudentCourseResponseDTO;
import com.example.student.dto.StudentRequestDTO;
import com.example.student.dto.StudentResponseDTO;
import com.example.student.entity.Student;
import com.example.student.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@RestController
@RequiredArgsConstructor
@RequestMapping("/students")
public class StudentController
{
    private final StudentService studentService;

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public APIResponse<StudentResponseDTO> saveStudent(@Valid @RequestBody StudentRequestDTO studentRequestDTO){
        StudentResponseDTO savedStudent = studentService.createStudent(studentRequestDTO);
        return APIResponse.<StudentResponseDTO>builder().success(true)
                .message("Student generated successfully").data(savedStudent).build();
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public APIResponse<StudentResponseDTO> getStudentById(@PathVariable Integer id){
        return APIResponse.<StudentResponseDTO>builder().success(true).message("Student retrieved successfully")
                .data(studentService.getStudentById(id)).build();
    }

    @GetMapping
    public APIResponse<List<StudentResponseDTO>> getAllStudents(){
        return APIResponse.<List<StudentResponseDTO>>builder().success(true).message("All students details fetched")
                .data(studentService.getAllStudents()).build();
    }

    @PutMapping("/{id}")
    public APIResponse<StudentResponseDTO> updateStudent(@PathVariable Integer id,
                                                         @RequestBody StudentRequestDTO studentRequestDTO){
        return APIResponse.<StudentResponseDTO>builder().success(true).message("Student updated successfully")
                .data(studentService.updateStudent(id, studentRequestDTO)).build();
    }

    @DeleteMapping("/{id}")
    public APIResponse<String> deleteStudent(@PathVariable Integer id){
        studentService.deleteStudent(id);
        return APIResponse.<String>builder().success(true).message("Student deleted successfully")
                .build();
    }

    //Pagination
    @GetMapping("/page")
    public Page<StudentResponseDTO> getAllStudentDetails(@RequestParam int page, @RequestParam int size){
        Pageable pageable = PageRequest.of(page, size);
        return studentService.getAllStudDetails(pageable);
    }

    @GetMapping("/{studId}/course/{courseId}")
    public CompletableFuture<APIResponse<StudentCourseResponseDTO>> getCourseDetailsForStudent(@PathVariable Integer studId,
                                                                                  @PathVariable Integer courseId){
        return studentService.getStudentWithCourseDetails(studId, courseId)
                .thenApply(response ->
                APIResponse.<StudentCourseResponseDTO>builder().success(true).message("Retrieve course detail")
                        .data(response).build());
    }
}
