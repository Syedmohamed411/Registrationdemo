package com.example.Registrationdemo.service;

import com.example.Registrationdemo.model.Student;
import com.example.Registrationdemo.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class Studentservice {

    private final StudentRepository repository;

    public Studentservice(StudentRepository repository) {
        this.repository = repository;
    }

    public void addStudent(Student student){
        repository.save(student);
    }
}
