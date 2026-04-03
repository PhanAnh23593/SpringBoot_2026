package com.example.Week3.service;

import com.example.Week3.dto.CreateStudentRequest;
import com.example.Week3.dto.UpdateStudentRequest;
import com.example.Week3.exception.DuplicateResourceException;
import com.example.Week3.exception.ResourceNotFoundException;
import com.example.Week3.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class StudentService {
    private final List<Student> students = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public List<Student> getAllStudents() {
        return students;
    }

    public Student getStudentById(Long id) {
        return students.stream()
                .filter(s -> s.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy sinh viên với ID: " + id));
    }

    public Student createStudent(CreateStudentRequest request) {
        boolean codeExists = students.stream().anyMatch(s -> s.getStudentCode().equals(request.getStudentCode()));
        if (codeExists) throw new DuplicateResourceException("Mã sinh viên đã tồn tại: " + request.getStudentCode());

        boolean emailExists = students.stream().anyMatch(s -> s.getEmail().equals(request.getEmail()));
        if (emailExists) throw new DuplicateResourceException("Email đã tồn tại: " + request.getEmail());

        Student newStudent = Student.builder()
                .id(idGenerator.getAndIncrement())
                .studentCode(request.getStudentCode())
                .name(request.getName())
                .email(request.getEmail())
                .phone(request.getPhone())
                .dateOfBirth(request.getDateOfBirth())
                .gpa(request.getGpa())
                .major(request.getMajor())
                .year(request.getYear())
                .build();

        students.add(newStudent);
        return newStudent;
    }

    public Student updateStudent(Long id, UpdateStudentRequest request) {
        Student existingStudent = getStudentById(id);

        // Check trùng email với sinh viên KHÁC
        boolean emailExists = students.stream()
                .anyMatch(s -> s.getEmail().equals(request.getEmail()) && !s.getId().equals(id));
        if (emailExists) throw new DuplicateResourceException("Email đã được sử dụng bởi sinh viên khác.");

        existingStudent.setName(request.getName());
        existingStudent.setEmail(request.getEmail());
        existingStudent.setPhone(request.getPhone());
        existingStudent.setDateOfBirth(request.getDateOfBirth());
        existingStudent.setGpa(request.getGpa());
        existingStudent.setMajor(request.getMajor());
        existingStudent.setYear(request.getYear());

        return existingStudent;
    }

    public void deleteStudent(Long id) {
        Student existingStudent = getStudentById(id);
        students.remove(existingStudent);
    }

    public List<Student> getStudentsByMajor(String major) {
        return students.stream()
                .filter(s -> s.getMajor().equalsIgnoreCase(major))
                .collect(Collectors.toList());
    }

    public List<Student> getHonorsStudents() {
        return students.stream()
                .filter(s -> s.getGpa() >= 3.6)
                .collect(Collectors.toList());
    }
}
