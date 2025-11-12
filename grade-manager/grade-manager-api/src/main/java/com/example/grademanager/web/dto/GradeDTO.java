
package com.example.grademanager.web.dto;

import com.example.grademanager.domain.Grade;
import java.math.BigDecimal;

public record GradeDTO(Long id, Long enrollmentId, Long assignmentId, BigDecimal value) {
  public static GradeDTO from(Grade g) {
    return new GradeDTO(g.getId(), g.getEnrollment().getId(), g.getAssignment().getId(), g.getValue());
  }
}
