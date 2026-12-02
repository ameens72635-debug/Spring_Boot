package com.example.demo.Controller;

import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Service.StudentService;
import com.example.demo.model.StudentEntity;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@RestController 
public class Student {
    public final StudentService service;
    public Student(StudentService service){
        this.service=service;
    }
    @GetMapping
    public String getMethodName() {
        return " Hello Ameen";
    }
    @PostMapping
    public StudentEntity postMethodName(@RequestBody StudentEntity student) {
    
        return service.addStudent(student);
    }
    
    
    
    
}
