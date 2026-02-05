package com.karate.karateclub.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.karate.karateclub.dto.StudentDashboardDTO;
import com.karate.karateclub.entity.Fee;
import com.karate.karateclub.entity.Student;
import com.karate.karateclub.repository.FeeRepository;
import com.karate.karateclub.repository.StudentRepository;

@RestController
@RequestMapping("/api/student")
@CrossOrigin
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private FeeRepository feeRepository;

    // DASHBOARD API
    @GetMapping("/dashboard/{studentId}")
    public StudentDashboardDTO getDashboard(@PathVariable Long studentId) {

        Student student = studentRepository.findById(studentId).orElse(null);

        if (student == null) {
            return null;
        }

        List<Fee> fees = feeRepository.findLatestFeeByStudentId(studentId);
        Fee latestFee = fees.isEmpty() ? null : fees.get(0);

        return new StudentDashboardDTO(student, latestFee);
    }
}
