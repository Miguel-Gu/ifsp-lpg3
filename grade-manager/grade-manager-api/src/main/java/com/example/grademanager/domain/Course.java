
package com.example.grademanager.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name="courses")
@Getter @Setter @NoArgsConstructor
public class Course {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @Column(nullable=false, length=120)
  private String code;

  @Column(nullable=false, length=200)
  private String title;

  @ManyToOne @JoinColumn(name="teacher_id")
  private Teacher teacher;
}
