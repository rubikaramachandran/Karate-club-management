package com.karate.karateclub.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.karate.karateclub.entity.Fee;

public interface FeeRepository extends JpaRepository<Fee, Long> {

    @Query("""
        SELECT f.month, SUM(f.amount)
        FROM Fee f
        WHERE f.status = 'PAID'
        GROUP BY f.month
    """)
    List<Object[]> getMonthlyCollection();
    
    List<Fee> findByStudentId(Long studentId); 
    
    @Query("SELECT f FROM Fee f WHERE f.studentId = :studentId")
    List<Fee> getFeesByStudent(@Param("studentId") Long studentId);

    
    @Query("""
    		SELECT f FROM Fee f
    		WHERE f.studentId = :studentId
    		ORDER BY f.id DESC
    		""")
    		List<Fee> findLatestFeeByStudentId(@Param("studentId") Long studentId);

    
    boolean existsByStudentIdAndMonth(Long studentId, String month);

    
    List<Fee> findAllByStudentIdAndMonth(Long studentId, String month);


     
     @Query("""
    		 SELECT f FROM Fee f
    		 WHERE f.studentId = :studentId
    		 AND UPPER(TRIM(f.month)) = UPPER(TRIM(:month))
    		 """)
    		 Fee findFeeSafe(Long studentId, String month);

    


    
}
