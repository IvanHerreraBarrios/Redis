package com.example.RedisForSpringBoot.service.contarct;

import com.example.RedisForSpringBoot.entities.Student;

import java.util.List;

public interface IStudentService {
    List<Student> findAll();
    Student save(Student student);
}
