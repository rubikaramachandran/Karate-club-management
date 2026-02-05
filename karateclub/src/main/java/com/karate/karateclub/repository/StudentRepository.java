package com.karate.karateclub.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.karate.karateclub.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
