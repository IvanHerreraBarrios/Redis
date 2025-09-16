package com.example.RedisForSpringBoot.controller;

import com.example.RedisForSpringBoot.entities.Student;
import com.example.RedisForSpringBoot.entities.StudentRequestDto;
import com.example.RedisForSpringBoot.service.contarct.IStudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/students")
public class StudentController {
    private final IStudentService studentService;

    @GetMapping("/v1/api")
    public List<Student> findAll() {
        return studentService.findAll();
    }

    @PostMapping("/v1/api")
    public ResponseEntity<Student> save(@RequestBody StudentRequestDto requestDto){

        return ResponseEntity.status(HttpStatus.CREATED).body(studentService.save(Student.builder()
                .nombre(requestDto.getNombre())
                .email(requestDto.getEmail())
                .build()));
    }

}
