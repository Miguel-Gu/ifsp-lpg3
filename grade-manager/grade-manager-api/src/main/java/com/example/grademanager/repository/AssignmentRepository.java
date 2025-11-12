
package com.example.grademanager.repository;

import com.example.grademanager.domain.Assignment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AssignmentRepository extends JpaRepository<Assignment, Long> {
  List<Assignment> findByCourseId(Long courseId);
}
