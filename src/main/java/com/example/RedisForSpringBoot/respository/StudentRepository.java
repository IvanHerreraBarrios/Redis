package com.example.RedisForSpringBoot.respository;

import com.example.RedisForSpringBoot.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
