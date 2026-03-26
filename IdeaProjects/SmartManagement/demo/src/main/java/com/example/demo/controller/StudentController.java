package com.example.demo.controller;

import ch.qos.logback.classic.spi.STEUtil;
import com.example.demo.Repository.Student;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

public class StudentController {

    private List<Student> students = new ArrayList<>(List.of(
            new Student(1,"mohamed",12.5),
            new Student(2,"hamid",18.02),
            new Student(3,"rabi3",15.00)
    ));

    @GetMapping("/students")
    public List<Student> getAllStudents(){
        return students;
    }
}
