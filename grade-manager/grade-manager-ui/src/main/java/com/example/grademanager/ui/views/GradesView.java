
package com.example.grademanager.ui.views;

import com.example.grademanager.ui.ApiClient;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.notification.Notification;
import com.vaadin.flow.component.numberfield.NumberField;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.router.PageTitle;
import com.vaadin.flow.router.Route;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;

@Route("")
@PageTitle("Lançamento de Notas")
@RequiredArgsConstructor
public class GradesView extends VerticalLayout {

  private final ApiClient api;

  public GradesView(ApiClient api) {
    this.api = api;
    NumberField enrollmentId = new NumberField("Enrollment Id");
    NumberField assignmentId = new NumberField("Assignment Id");
    NumberField value = new NumberField("Nota (0-10)");

    Button salvar = new Button("Salvar", e -> {
      api.saveGrade(enrollmentId.getValue().longValue(), assignmentId.getValue().longValue(),
          new BigDecimal(value.getValue().toString()))
        .subscribe(v -> Notification.show("Nota salva"),
                   err -> Notification.show("Erro ao salvar"));
    });

    Button media = new Button("Ver Média", e -> {
      api.average(enrollmentId.getValue().longValue())
        .subscribe(avg -> Notification.show("Média: " + avg),
                   err -> Notification.show("Erro ao calcular média"));
    });

    add(enrollmentId, assignmentId, value, salvar, media);
  }
}
