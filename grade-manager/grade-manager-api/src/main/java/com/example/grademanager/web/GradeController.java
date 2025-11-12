
package com.example.grademanager.web;

import com.example.grademanager.service.GradeService;
import com.example.grademanager.web.dto.GradeDTO;
import com.example.grademanager.web.dto.GradeUpsertDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/grades")
@RequiredArgsConstructor
public class GradeController {

  private final GradeService gradeService;

  @PostMapping
  @PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
  public ResponseEntity<GradeDTO> upsert(@RequestBody GradeUpsertDTO dto) {
    var saved = gradeService.upsert(dto.enrollmentId(), dto.assignmentId(), dto.value());
    return ResponseEntity.ok(GradeDTO.from(saved));
  }

  @GetMapping("/average/{enrollmentId}")
  public ResponseEntity<BigDecimal> avg(@PathVariable Long enrollmentId) {
    return ResponseEntity.ok(gradeService.weightedAverage(enrollmentId));
  }
}
