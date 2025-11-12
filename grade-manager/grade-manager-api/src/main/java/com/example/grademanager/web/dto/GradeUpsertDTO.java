
package com.example.grademanager.web.dto;

import java.math.BigDecimal;
public record GradeUpsertDTO(Long enrollmentId, Long assignmentId, BigDecimal value) {}
