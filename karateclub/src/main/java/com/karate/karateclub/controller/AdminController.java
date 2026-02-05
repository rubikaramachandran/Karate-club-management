package com.karate.karateclub.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.Query;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.karate.karateclub.entity.Batch;
import com.karate.karateclub.entity.Fee;
import com.karate.karateclub.entity.Student;
import com.karate.karateclub.repository.BatchRepository;
import com.karate.karateclub.repository.FeeRepository;
import com.karate.karateclub.repository.StudentRepository;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin
public class AdminController {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private FeeRepository feeRepository;

    @Autowired
    private BatchRepository batchRepository;

    // ================= STUDENTS =================

    // ADD student
    @PostMapping("/students")
    public Student addStudent(@RequestBody Student student) {
        return studentRepository.save(student);
    }

    // VIEW all students
    @GetMapping("/students")
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // UPDATE student
    @PutMapping("/students/{id}")
    public ResponseEntity<Student> updateStudent(
            @PathVariable Long id,
            @RequestBody Student updatedStudent) {

        Student student = studentRepository.findById(id).orElse(null);

        if (student == null) {
            return ResponseEntity.notFound().build();
        }

        student.setName(updatedStudent.getName());
        student.setAge(updatedStudent.getAge());
        student.setBelt(updatedStudent.getBelt());

        return ResponseEntity.ok(studentRepository.save(student));
    }

    // DELETE student
    @DeleteMapping("/students/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Long id) {

        if (!studentRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }

        studentRepository.deleteById(id);
        return ResponseEntity.ok("Student deleted successfully");
    }

    // ASSIGN student to batch (SAFE VERSION)
    @PutMapping("/students/assign-batch")
    public ResponseEntity<Student> assignStudentToBatch(
            @RequestParam Long studentId,
            @RequestParam Long batchId) {

        Student student = studentRepository.findById(studentId).orElse(null);

        if (student == null) {
            return ResponseEntity.notFound().build();
        }

        student.setBatchId(batchId);
        return ResponseEntity.ok(studentRepository.save(student));
    }

    // ================= FEES =================

    // ADD fee
    @PostMapping("/fees")
    public Fee addFee(@RequestBody Fee fee) {
        return feeRepository.save(fee);
    }

    // VIEW all fees
    @GetMapping("/fees")
    public List<Fee> getAllFees() {
        return feeRepository.findAll();
    }

    // UPDATE fee status
    @PutMapping("/fees/{id}")
    public ResponseEntity<Fee> updateFeeStatus(
            @PathVariable Long id,
            @RequestBody Fee updatedFee) {

        Fee fee = feeRepository.findById(id).orElse(null);

        if (fee == null) {
            return ResponseEntity.notFound().build();
        }

        fee.setStatus(updatedFee.getStatus());
        return ResponseEntity.ok(feeRepository.save(fee));
    }

    // VIEW fees by student
    @GetMapping("/fees/student/{studentId}")
    public ResponseEntity<?> getFeesByStudent(@PathVariable Long studentId) {

        List<Fee> fees = feeRepository.findByStudentId(studentId);

        if (fees.isEmpty()) {
            return ResponseEntity
                    .status(404)
                    .body("No fees found for studentId = " + studentId);
        }

        return ResponseEntity.ok(fees);
    }

   
    // ================= BATCHES =================

    // ADD batch
    @PostMapping("/batches")
    public Batch addBatch(@RequestBody Batch batch) {
        return batchRepository.save(batch);
    }

    // VIEW all batches
    @GetMapping("/batches")
    public List<Batch> getAllBatches() {
        return batchRepository.findAll();
    }
    
 // DASHBOARD: Monthly collection
    @GetMapping("/dashboard/collection")
    public List<Object[]> getMonthlyCollection() {
        return feeRepository.getMonthlyCollection();
    }


    
 // VIEW student count per batch
    @GetMapping("/batches/student-count")
    public List<Object[]> getStudentCountPerBatch() {
        return batchRepository.getStudentCountPerBatch();
    }

  
    @PostMapping("/fees/generate-monthly")
    public ResponseEntity<String> generateMonthlyFees(
            @RequestParam String month,
            @RequestParam int amount) {

        List<Student> students = studentRepository.findAll();
        int createdCount = 0;

        for (Student student : students) {

            boolean exists = feeRepository.existsByStudentIdAndMonth(
                    student.getId(), month
            );

            if (!exists) {
                Fee fee = new Fee();
                fee.setStudentId(student.getId());
                fee.setMonth(month);
                fee.setAmount(amount);
                fee.setStatus("UNPAID");

                feeRepository.save(fee);
                createdCount++;
            }
        }

        return ResponseEntity.ok(
            "Monthly fees generated for " + createdCount + " students"
        );
    }
    
   
    
    @PutMapping("/fees/pay")
    public ResponseEntity<?> payFee(
            @RequestParam Long studentId,
            @RequestParam String month
            )
    
    {
    	month = month.trim().toUpperCase();


        List<Fee> fees =
            feeRepository.findAllByStudentIdAndMonth(studentId, month);

        if (fees.isEmpty()) {
            return ResponseEntity
                .badRequest()
                .body("No fee found for this student & month");
        }

        Fee fee = fees.get(0); // take latest / first

        if ("PAID".equalsIgnoreCase(fee.getStatus())) {
            return ResponseEntity
                .badRequest()
                .body("Fee already PAID");
        }

        fee.setStatus("PAID");
        feeRepository.save(fee);

        return ResponseEntity.ok("Fee marked PAID");
    }





}
