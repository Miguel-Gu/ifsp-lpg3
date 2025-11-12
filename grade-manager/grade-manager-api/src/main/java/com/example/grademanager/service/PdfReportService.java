
package com.example.grademanager.service;

import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Stream;

@Service
public class PdfReportService {

  public byte[] transcript(String studentName, String termName, List<TranscriptRow> rows, BigDecimal gpa) {
    try (var baos = new ByteArrayOutputStream()) {
      Document doc = new Document();
      PdfWriter.getInstance(doc, baos);
      doc.open();
      doc.add(new Paragraph("Histórico Acadêmico"));
      doc.add(new Paragraph("Aluno: " + studentName));
      doc.add(new Paragraph("Período: " + termName));
      doc.add(new Paragraph(" "));

      PdfPTable table = new PdfPTable(4);
      Stream.of("Código","Disciplina","Média","Situação").forEach(h -> table.addCell(new PdfPCell(new Phrase(h))));
      for (var r : rows) {
        table.addCell(r.courseCode());
        table.addCell(r.courseTitle());
        table.addCell(r.average().toPlainString());
        table.addCell(r.average().compareTo(new BigDecimal("6.00"))>=0 ? "Aprovado" : "Reprovado");
      }
      doc.add(table);
      doc.add(new Paragraph("GPA: " + gpa.toPlainString()));
      doc.close();
      return baos.toByteArray();
    } catch (DocumentException | IOException e) {
      throw new RuntimeException(e);
    }
  }

  public record TranscriptRow(String courseCode, String courseTitle, java.math.BigDecimal average) {}
}
