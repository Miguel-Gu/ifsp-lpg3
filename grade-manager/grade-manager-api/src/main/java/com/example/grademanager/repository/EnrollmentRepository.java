
package com.example.grademanager.repository;

import com.example.grademanager.domain.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
  List<Enrollment> findByStudentId(Long studentId);
  Optional<Enrollment> findByStudentIdAndCourseIdAndTermId(Long s, Long c, Long t);
}
