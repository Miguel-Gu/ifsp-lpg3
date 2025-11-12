
package com.example.grademanager.repository;

import com.example.grademanager.domain.Grade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

public interface GradeRepository extends JpaRepository<Grade, Long> {
  List<Grade> findByEnrollmentId(Long enrollmentId);

  @Query("""
    select coalesce(sum(g.value * a.weight),0)
    from Grade g join g.assignment a
    where g.enrollment.id = :enrollmentId
  """)
  BigDecimal weightedAverage(@Param("enrollmentId") Long enrollmentId);
}
