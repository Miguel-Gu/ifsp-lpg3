
package com.example.grademanager.web;

import com.example.grademanager.service.ExcelReportService;
import com.example.grademanager.service.PdfReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/reports")
@RequiredArgsConstructor
public class ReportsController {

  private final PdfReportService pdfReportService;
  private final ExcelReportService excelReportService;

  @GetMapping(value = "/transcript/{studentId}.pdf", produces = MediaType.APPLICATION_PDF_VALUE)
  public ResponseEntity<byte[]> transcript(@PathVariable Long studentId, @RequestParam(required=false) Long termId) {
    var rows = List.of(
      new PdfReportService.TranscriptRow("CS101","Algoritmos", new BigDecimal("8.50")),
      new PdfReportService.TranscriptRow("DB200","Banco de Dados", new BigDecimal("7.40"))
    );
    var bytes = pdfReportService.transcript("Aluno " + studentId,
        termId==null? "Geral" : ("Termo " + termId), rows, new BigDecimal("7.95"));
    return ResponseEntity.ok()
      .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=transcript-"+studentId+".pdf")
      .body(bytes);
  }

  @GetMapping(value = "/grades.xlsx", produces = "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")
  public ResponseEntity<byte[]> courseGrades(@RequestParam String courseCode) {
    var rows = List.of(
      new ExcelReportService.CourseGradeRow("RA001","Alice", new BigDecimal("8.1")),
      new ExcelReportService.CourseGradeRow("RA002","Bob", new BigDecimal("6.7"))
    );
    var bytes = excelReportService.courseGradesSheet(courseCode, rows);
    return ResponseEntity.ok()
      .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=grades-"+courseCode+".xlsx")
      .body(bytes);
  }
}
