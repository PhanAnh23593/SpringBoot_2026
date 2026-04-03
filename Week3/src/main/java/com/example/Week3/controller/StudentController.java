package com.example.Week3.controller;
import com.example.Week3.dto.ApiResponse;
import com.example.Week3.dto.CreateStudentRequest;
import com.example.Week3.dto.UpdateStudentRequest;
import com.example.Week3.model.Student;
import com.example.Week3.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    private <T> ResponseEntity<ApiResponse<T>> createSuccessResponse(T data, HttpStatus status, String message) {
        ApiResponse<T> response = ApiResponse.<T>builder()
                .status(status.value())
                .message(message)
                .data(data)
                .build();
        return new ResponseEntity<>(response, status);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Student>>> getAllStudents() {
        return createSuccessResponse(studentService.getAllStudents(), HttpStatus.OK, "Lấy danh sách thành công");
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Student>> getStudentById(@PathVariable Long id) {
        return createSuccessResponse(studentService.getStudentById(id), HttpStatus.OK, "Tìm thấy sinh viên");
    }

    @PostMapping
    public ResponseEntity<ApiResponse<Student>> createStudent(@Valid @RequestBody CreateStudentRequest request) {
        Student newStudent = studentService.createStudent(request);
        return createSuccessResponse(newStudent, HttpStatus.CREATED, "Tạo sinh viên thành công");
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Student>> updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody UpdateStudentRequest request) {
        Student updatedStudent = studentService.updateStudent(id, request);
        return createSuccessResponse(updatedStudent, HttpStatus.OK, "Cập nhật thành công");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return createSuccessResponse(null, HttpStatus.OK, "Xóa sinh viên thành công");
    }

    @GetMapping("/major/{major}")
    public ResponseEntity<ApiResponse<List<Student>>> getStudentsByMajor(@PathVariable String major) {
        return createSuccessResponse(studentService.getStudentsByMajor(major), HttpStatus.OK, "Lọc theo ngành thành công");
    }

    @GetMapping("/honors")
    public ResponseEntity<ApiResponse<List<Student>>> getHonorsStudents() {
        return createSuccessResponse(studentService.getHonorsStudents(), HttpStatus.OK, "Lấy danh sách sinh viên xuất sắc thành công");
    }
}
