CREATE DATABASE IF biblioteca_digital
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE biblioteca_digital;

CREATE TABLE IF Usuario (
  id BIGINT NOT NULL AUTO_INCREMENT,
  nome VARCHAR(120) NOT NULL,
  email VARCHAR(160) NOT NULL UNIQUE,
  senha VARCHAR(128) NOT NULL,
  PRIMARY KEY (id)
);

CREATE TABLE IF Livro (
  id BIGINT NOT NULL AUTO_INCREMENT,
  nome VARCHAR(160) NOT NULL,
  genero VARCHAR(100) NOT NULL,
  localizacao VARCHAR(100) NOT NULL,
  PRIMARY KEY (id)
);

CREATE TABLE IF Emprestimo (
  id BIGINT NOT NULL AUTO_INCREMENT,
  usuario_id BIGINT NOT NULL,
  livro_id BIGINT NOT NULL,
  dataEmprestimo DATE NOT NULL,
  dataDevolucaoPrevista DATE NOT NULL,
  dataDevolucaoReal DATE NULL,
  PRIMARY KEY (id),
  CONSTRAINT fk_emprestimo_usuario FOREIGN KEY (usuario_id) REFERENCES Usuario(id),
  CONSTRAINT fk_emprestimo_livro FOREIGN KEY (livro_id) REFERENCES Livro(id)
);
