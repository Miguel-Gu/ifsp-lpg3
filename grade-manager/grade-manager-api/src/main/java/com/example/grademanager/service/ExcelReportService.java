
package com.example.grademanager.service;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

@Service
public class ExcelReportService {

  public byte[] courseGradesSheet(String courseCode, List<CourseGradeRow> rows) {
    try (var wb = new XSSFWorkbook(); var bos = new ByteArrayOutputStream()) {
      var sheet = wb.createSheet("Notas " + courseCode);
      var header = sheet.createRow(0);
      header.createCell(0).setCellValue("RA");
      header.createCell(1).setCellValue("Aluno");
      header.createCell(2).setCellValue("Média");

      int i=1;
      for (var r : rows) {
        var row = sheet.createRow(i++);
        row.createCell(0).setCellValue(r.registration());
        row.createCell(1).setCellValue(r.student());
        row.createCell(2).setCellValue(r.average().doubleValue());
      }
      wb.write(bos);
      return bos.toByteArray();
    } catch (IOException e) { throw new RuntimeException(e); }
  }
  public record CourseGradeRow(String registration, String student, BigDecimal average) {}
}
