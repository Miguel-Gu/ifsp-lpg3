CREATE DATABASE gerencia_notas;

USE gerencia_notas;

CREATE TABLE usuarios (
  id            BIGINT PRIMARY KEY AUTO_INCREMENT,
  email         VARCHAR(150) UNIQUE NOT NULL,
  senha_hash    VARCHAR(120) NOT NULL,
  nome_completo VARCHAR(120) NOT NULL
) ENGINE=InnoDB;

CREATE TABLE alunos (
  id                 BIGINT PRIMARY KEY AUTO_INCREMENT,
  usuario_id         BIGINT UNIQUE NOT NULL,
  registro_academico VARCHAR(30) UNIQUE NOT NULL,
  CONSTRAINT fk_aluno_usuario FOREIGN KEY (usuario_id) REFERENCES usuarios(id) ON DELETE CASCADE
) ENGINE=InnoDB;

CREATE TABLE professores (
  id               BIGINT PRIMARY KEY AUTO_INCREMENT,
  usuario_id       BIGINT UNIQUE NOT NULL,
  codigo_funcional VARCHAR(30) UNIQUE NOT NULL,
  CONSTRAINT fk_prof_usuario FOREIGN KEY (usuario_id) REFERENCES usuarios(id) ON DELETE CASCADE
) ENGINE=InnoDB;

CREATE TABLE periodos (
  id          BIGINT PRIMARY KEY AUTO_INCREMENT,
  nome        VARCHAR(40) NOT NULL,
  data_inicio DATE,
  data_fim    DATE
) ENGINE=InnoDB;

CREATE TABLE disciplinas (
  id           BIGINT PRIMARY KEY AUTO_INCREMENT,
  codigo       VARCHAR(120) NOT NULL,
  titulo       VARCHAR(200) NOT NULL,
  professor_id BIGINT,
  CONSTRAINT fk_disc_prof FOREIGN KEY (professor_id) REFERENCES professores(id) ON DELETE SET NULL
) ENGINE=InnoDB;

CREATE TABLE matriculas (
  id            BIGINT PRIMARY KEY AUTO_INCREMENT,
  aluno_id      BIGINT NOT NULL,
  disciplina_id BIGINT NOT NULL,
  periodo_id    BIGINT NOT NULL,
  CONSTRAINT fk_mat_aluno   FOREIGN KEY (aluno_id)      REFERENCES alunos(id)       ON DELETE CASCADE,
  CONSTRAINT fk_mat_disc    FOREIGN KEY (disciplina_id)  REFERENCES disciplinas(id)  ON DELETE CASCADE,
  CONSTRAINT fk_mat_periodo FOREIGN KEY (periodo_id)     REFERENCES periodos(id)     ON DELETE CASCADE,
  CONSTRAINT uk_mat_aluno_disc_periodo UNIQUE (aluno_id, disciplina_id, periodo_id)
) ENGINE=InnoDB;

CREATE TABLE avaliacoes (
  id            BIGINT PRIMARY KEY AUTO_INCREMENT,
  disciplina_id BIGINT NOT NULL,
  nome          VARCHAR(150) NOT NULL,
  peso          DECIMAL(6,3) NOT NULL,
  CONSTRAINT fk_av_disc FOREIGN KEY (disciplina_id) REFERENCES disciplinas(id) ON DELETE CASCADE
) ENGINE=InnoDB;

CREATE TABLE notas (
  id           BIGINT PRIMARY KEY AUTO_INCREMENT,
  matricula_id BIGINT NOT NULL,
  avaliacao_id BIGINT NOT NULL,
  valor        DECIMAL(5,2) NOT NULL,
  CONSTRAINT fk_nota_mat FOREIGN KEY (matricula_id) REFERENCES matriculas(id)  ON DELETE CASCADE,
  CONSTRAINT fk_nota_av  FOREIGN KEY (avaliacao_id) REFERENCES avaliacoes(id)  ON DELETE CASCADE,
  CONSTRAINT uk_nota_mat_av UNIQUE (matricula_id, avaliacao_id)
) ENGINE=InnoDB;

CREATE INDEX idx_notas_matricula   ON notas(matricula_id);
CREATE INDEX idx_avaliacoes_disc   ON avaliacoes(disciplina_id);
CREATE INDEX idx_matriculas_aluno  ON matriculas(aluno_id);
