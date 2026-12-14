package com.example.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.entity.student;
import com.example.repositry.StudentRepository;



@Service
public class StudentService {
    private final StudentRepository  repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public student saveStudent(student student) {
        return repository.save(student);
    }

    public List<student> getAllStudents() {
        return repository.findAll();
    }

// Get student by ID
    public student getStudentById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // Update student
    public student updateStudent(Long id, student student) {

        student existingStudent = repository.findById(id).orElse(null);

        if (existingStudent != null) {
            existingStudent.setName(student.getName());
            existingStudent.setCourse(student.getCourse());
            existingStudent.setAge(student.getAge());

            return repository.save(existingStudent);
        }

        return null;
    }

    // Delete student
    public void deleteStudent(Long id) {
        repository.deleteById(id);
    }
    
}
