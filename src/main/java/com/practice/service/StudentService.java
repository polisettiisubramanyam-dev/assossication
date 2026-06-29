package com.practice.service;

import com.practice.entity.StudentEntity;
import com.practice.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    StudentRepository repository;

    public String save(StudentEntity student) {
        repository.save(student);
        return "successfully saved....";
    }

    public StudentEntity findById(int id) {
        Optional<StudentEntity> entity = repository.findById(id);
        if(entity.isPresent()) {
            return entity.get();
        } else {
            return null;
        }
    }
}
