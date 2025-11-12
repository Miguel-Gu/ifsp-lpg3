
package com.example.grademanager.repository;

import com.example.grademanager.domain.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TeacherRepository extends JpaRepository<Teacher, Long> {
  Optional<Teacher> findByEmployeeCode(String employeeCode);
}
