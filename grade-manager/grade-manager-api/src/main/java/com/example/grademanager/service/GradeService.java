
package com.example.grademanager.service;

import com.example.grademanager.domain.Assignment;
import com.example.grademanager.domain.Enrollment;
import com.example.grademanager.domain.Grade;
import com.example.grademanager.repository.GradeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Service
@RequiredArgsConstructor
public class GradeService {

  private final GradeRepository gradeRepo;

  @Transactional
  public Grade upsert(Long enrollmentId, Long assignmentId, BigDecimal value) {
    if (value.compareTo(BigDecimal.ZERO) < 0 || value.compareTo(new BigDecimal("10.00")) > 0) {
      throw new IllegalArgumentException("Nota deve estar entre 0 e 10");
    }
    Grade g = gradeRepo.findAll().stream()
      .filter(x -> x.getEnrollment().getId().equals(enrollmentId) && x.getAssignment().getId().equals(assignmentId))
      .findFirst().orElseGet(() -> {
        Grade ng = new Grade();
        Enrollment e = new Enrollment(); e.setId(enrollmentId); ng.setEnrollment(e);
        Assignment a = new Assignment(); a.setId(assignmentId); ng.setAssignment(a);
        return ng;
      });
    g.setValue(value);
    return gradeRepo.save(g);
  }

  @Transactional(readOnly = true)
  public BigDecimal weightedAverage(Long enrollmentId) {
    var avg = gradeRepo.weightedAverage(enrollmentId);
    return avg == null ? BigDecimal.ZERO : avg.setScale(2, RoundingMode.HALF_UP);
  }
}
