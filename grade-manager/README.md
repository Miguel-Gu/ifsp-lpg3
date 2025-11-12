
# Grade Manager (Java)
Dois projetos separados:

- **grade-manager-api**: Spring Boot 3 (REST + JPA + Security/JWT + PDF/Excel)
- **grade-manager-ui**: Vaadin 24 (Java) consumindo a API por JWT

## Como rodar

1) Suba o MySQL (opcionalmente via Docker) e crie o esquema com o SQL abaixo.
2) Rode `grade-manager-api` (porta 8080): `mvn -q spring-boot:run`
3) Rode `grade-manager-ui` (porta 8081): `mvn -q spring-boot:run`

Swagger: http://localhost:8080/swagger

## Banco de Dados (MySQL)
Use o script fornecido pelo solicitante (abaixo).

```sql
CREATE DATABASE gerencia_notas;
USE gerencia_notas;

CREATE TABLE roles (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(30) UNIQUE NOT NULL
) ENGINE=InnoDB;

CREATE TABLE users (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  email VARCHAR(150) UNIQUE NOT NULL,
  password_hash VARCHAR(120) NOT NULL,
  full_name VARCHAR(120) NOT NULL
) ENGINE=InnoDB;

CREATE TABLE user_roles (
  user_id BIGINT NOT NULL,
  role_id BIGINT NOT NULL,
  PRIMARY KEY(user_id, role_id),
  CONSTRAINT fk_user_roles_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE,
  CONSTRAINT fk_user_roles_role FOREIGN KEY (role_id) REFERENCES roles(id) ON DELETE CASCADE
) ENGINE=InnoDB;

CREATE TABLE students (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  user_id BIGINT UNIQUE NOT NULL,
  registration_code VARCHAR(30) UNIQUE NOT NULL,
  CONSTRAINT fk_students_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
) ENGINE=InnoDB;

CREATE TABLE teachers (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  user_id BIGINT UNIQUE NOT NULL,
  employee_code VARCHAR(30) UNIQUE NOT NULL,
  CONSTRAINT fk_teachers_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
) ENGINE=InnoDB;

CREATE TABLE terms (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  name VARCHAR(40) NOT NULL,
  start_date DATE,
  end_date DATE
) ENGINE=InnoDB;

CREATE TABLE courses (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  code VARCHAR(120) NOT NULL,
  title VARCHAR(200) NOT NULL,
  teacher_id BIGINT,
  CONSTRAINT fk_courses_teacher FOREIGN KEY (teacher_id) REFERENCES teachers(id) ON DELETE SET NULL
) ENGINE=InnoDB;

CREATE TABLE enrollments (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  student_id BIGINT NOT NULL,
  course_id BIGINT NOT NULL,
  term_id BIGINT NOT NULL,
  CONSTRAINT fk_enroll_student FOREIGN KEY (student_id) REFERENCES students(id) ON DELETE CASCADE,
  CONSTRAINT fk_enroll_course FOREIGN KEY (course_id) REFERENCES courses(id) ON DELETE CASCADE,
  CONSTRAINT fk_enroll_term FOREIGN KEY (term_id) REFERENCES terms(id) ON DELETE CASCADE,
  CONSTRAINT uk_enr_student_course_term UNIQUE (student_id, course_id, term_id)
) ENGINE=InnoDB;

CREATE TABLE assignments (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  course_id BIGINT NOT NULL,
  name VARCHAR(150) NOT NULL,
  weight DECIMAL(6,3) NOT NULL,
  CONSTRAINT fk_assign_course FOREIGN KEY (course_id) REFERENCES courses(id) ON DELETE CASCADE
) ENGINE=InnoDB;

CREATE TABLE grades (
  id BIGINT PRIMARY KEY AUTO_INCREMENT,
  enrollment_id BIGINT NOT NULL,
  assignment_id BIGINT NOT NULL,
  value DECIMAL(5,2) NOT NULL,
  CONSTRAINT fk_grade_enrollment FOREIGN KEY (enrollment_id) REFERENCES enrollments(id) ON DELETE CASCADE,
  CONSTRAINT fk_grade_assignment FOREIGN KEY (assignment_id) REFERENCES assignments(id) ON DELETE CASCADE,
  CONSTRAINT uk_grade_enrollment_assignment UNIQUE (enrollment_id, assignment_id)
) ENGINE=InnoDB;

CREATE INDEX idx_grades_enrollment ON grades(enrollment_id);
CREATE INDEX idx_assignments_course ON assignments(course_id);
CREATE INDEX idx_enrollments_student ON enrollments(student_id);
```
