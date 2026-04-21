package com.example.demo.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.demo.entity.Student;
import com.example.demo.service.StudentService;

@RestController
@RequestMapping("/students")
public class Studentcontroller {

    @Autowired
    private StudentService service;

    @PostMapping
    public Student saveStudent(@RequestBody Student student) {
        return service.saveStudent(student);
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return service.getAllStudents();
    }

//    @GetMapping("/{id}")
//    public Student getStudentById(@PathVariable Integer id) {
//        return service.getStudentById(id);
//    }
//
//    @DeleteMapping("/{id}")
//    public String deleteStudent(@PathVariable Integer id) {
//        service.deleteStudent(id);
//        return "Student deleted successfully";
    }

