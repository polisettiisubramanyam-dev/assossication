package com.practice.controller;

import com.practice.entity.StudentEntity;
import com.practice.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class StudentController {

    @Autowired
    StudentService studentService;
    @PostMapping("/save")
    public ResponseEntity<String> save(@RequestBody StudentEntity entity) {
        String status = studentService.save(entity);
        return ResponseEntity.ok().body(status);
    }

    @GetMapping("/find/{id}")
    public ResponseEntity<StudentEntity> find(@PathVariable int id) {
        StudentEntity student = studentService.findById(id);
        if(student == null) {
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
        } else {
            return ResponseEntity.ok().body(student);
        }
    }
}
