package com.example.demo.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.demo.entity.Student;
import com.example.demo.repository.Studentrepo;

@Service
public class StudentService {

    @Autowired
    private Studentrepo repository;

    public Student saveStudent(Student student) {
        return repository.save(student);
    }

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

//    public Student getStudentById(Integer id) {
//        return repository.findById(id).orElse(null);
//    }
//
//    public void deleteStudent(Integer id) {
//        repository.deleteById(id);
//    }
}
