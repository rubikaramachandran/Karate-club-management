package com.karate.karateclub.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.karate.karateclub.entity.Batch;

public interface BatchRepository extends JpaRepository<Batch, Long> {

    @Query("""
        SELECT b.name, COUNT(s.id)
        FROM Batch b
        LEFT JOIN Student s ON b.id = s.batchId
        GROUP BY b.name
    """)
    List<Object[]> getStudentCountPerBatch();
}
