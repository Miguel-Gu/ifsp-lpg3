
package com.example.grademanager.repository;

import com.example.grademanager.domain.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {
  Optional<Student> findByRegistrationCode(String registrationCode);
}
