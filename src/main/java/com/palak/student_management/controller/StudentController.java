package com.palak.student_management.controller;

import com.palak.student_management.entity.Student;
import com.palak.student_management.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentRepository studentRepository;

    @Autowired
    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Show Add Student Form
    @GetMapping("/signup")
    public String showSignupForm(Student student) {
        return "add-student";
    }

    // Display All Students
    @GetMapping("/list")
    public String showUpdateForm(Model model) {
        model.addAttribute("students", studentRepository.findAll());
        return "index";
    }

    // Add Student
    @PostMapping("/add")
    public String addStudent(Student student,
                             BindingResult result,
                             Model model) {

        if (result.hasErrors()) {
            return "add-student";
        }

        studentRepository.save(student);

        return "redirect:list";
    }

    // Show Update Form
    @GetMapping("/edit/{id}")
    public String showUpdateForm(@PathVariable("id") Long id,
                                 Model model) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Invalid Student Id : " + id));

        model.addAttribute("student", student);

        return "update-student";
    }

    // Update Student
    @PostMapping("/update/{id}")
    public String updateStudent(@PathVariable("id") Long id,
                                Student student,
                                BindingResult result,
                                Model model) {

        if (result.hasErrors()) {
            student.setId(id);
            return "update-student";
        }

        studentRepository.save(student);

        model.addAttribute("students", studentRepository.findAll());

        return "index";
    }

    // Delete Student
    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable("id") Long id,
                                Model model) {

        Student student = studentRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("Invalid Student Id : " + id));

        studentRepository.delete(student);

        model.addAttribute("students", studentRepository.findAll());

        return "index";
    }

}