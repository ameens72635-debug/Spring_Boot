package com.example.demo.DAO;

import org.springframework.stereotype.Component;

import com.example.demo.Repository.StudentRepository;
import com.example.demo.model.StudentEntity;

import tools.jackson.databind.jsontype.impl.StdSubtypeResolver;
@Component 
public class StudentDAO {
    private  StudentRepository repository;
    public StudentDAO(StudentRepository repository){
        this.repository=repository;
    }
    public StudentEntity saveStudent(StudentEntity student){
        return repository.save(student);
    }
}
