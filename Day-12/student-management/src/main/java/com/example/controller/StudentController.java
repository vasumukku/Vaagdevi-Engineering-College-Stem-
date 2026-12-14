package com.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.example.entity.student;
import com.example.service.StudentService;

import org.springframework.ui.Model;

@Controller
public class StudentController {
    private final StudentService service;

    public StudentController(StudentService service) {
        this.service = service;
    }

    // Display all students
    @GetMapping("/")
    public String home(Model model) {

        model.addAttribute("students", service.getAllStudents());

        return "index";
    } 


     // Show add student page
    @GetMapping("/add")
    public String addStudentPage(Model model) {

        model.addAttribute("student", new student());

        return "add-student";
    }

    // Save student
    @PostMapping("/save")
    public String saveStudent(@ModelAttribute student student) {

        service.saveStudent(student);

        return "redirect:/";
    }

    // Show edit page
    @GetMapping("/edit/{id}")
    public String editStudent(@PathVariable Long id, Model model) {

        model.addAttribute("student", service.getStudentById(id));

        return "edit-student";
    }

    // Update student
    @PostMapping("/update/{id}")
    public String updateStudent(
            @PathVariable Long id,
            @ModelAttribute student student) {

        service.updateStudent(id, student);

        return "redirect:/";
    }

    // Delete student
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {

        service.deleteStudent(id);

        return "redirect:/";
    }

}
