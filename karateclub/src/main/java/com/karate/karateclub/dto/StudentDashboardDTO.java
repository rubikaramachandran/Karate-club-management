package com.karate.karateclub.dto;

import com.karate.karateclub.entity.Fee;
import com.karate.karateclub.entity.Student;

public class StudentDashboardDTO {

    private Student student;
    private Fee latestFee;

    public StudentDashboardDTO(Student student, Fee latestFee) {
        this.student = student;
        this.latestFee = latestFee;
    }

    public Student getStudent() {
        return student;
    }

    public Fee getLatestFee() {
        return latestFee;
    }
}
