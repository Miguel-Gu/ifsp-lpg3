
package com.example.grademanager.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="enrollments")
@Getter @Setter @NoArgsConstructor
public class Enrollment {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @ManyToOne(optional=false) @JoinColumn(name="student_id")
  private Student student;

  @ManyToOne(optional=false) @JoinColumn(name="course_id")
  private Course course;

  @ManyToOne(optional=false) @JoinColumn(name="term_id")
  private Term term;
}
