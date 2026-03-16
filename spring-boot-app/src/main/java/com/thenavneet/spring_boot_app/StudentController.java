package com.thevarungupta.spring.boot.app;

import org.springframework.web.bind.annotation.*;

@RestController
public class StudentController {

    @GetMapping("/students")
    public String getStudent(){
        return "Get Method";
    }

    @PostMapping("/students")
    public String addStudent(){
        return "Post Method";
    }

    @PutMapping("/students")
    public String updateStudent(){
        return "Put Method";
    }

    @DeleteMapping("/students")
    public String deleteStudent(){
        return "Delete Method";
    }
}
