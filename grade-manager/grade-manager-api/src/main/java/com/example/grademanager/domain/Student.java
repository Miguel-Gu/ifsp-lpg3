
package com.example.grademanager.domain;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "students")
@Getter @Setter @NoArgsConstructor
public class Student {
  @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
  private Long id;

  @OneToOne(optional=false) @JoinColumn(name="user_id", unique = true, nullable = false)
  private User user;

  @Column(name="registration_code", unique = true, nullable = false, length = 30)
  private String registrationCode;
}
