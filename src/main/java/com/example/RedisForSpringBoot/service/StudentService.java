package com.example.RedisForSpringBoot.service;

import com.example.RedisForSpringBoot.entities.Student;
import com.example.RedisForSpringBoot.respository.StudentRepository;
import com.example.RedisForSpringBoot.service.contarct.IStudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService implements IStudentService {

    private final StudentRepository studentRepository;
    @Override
    //@Cacheable("findAll")
    @CacheEvict(value = "findAllStudents", allEntries = true) //  Cache evedict si hay actualizacion o delete, busca en base de datos
    //A LAS CLASES DE INPUT OUTPUT, DEBEN TENER CONSTRUCTOR VACIO E IMPLEMENTAR SERIALIZABLE, POR ESO ENTITY ES SERIALIZABLE
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    @Override
    public Student save(Student student) {
        return studentRepository.save(student);
    }
}
