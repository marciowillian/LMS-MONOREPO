CREATE TABLE IF NOT EXISTS estudantes (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    primeiro_nome VARCHAR(255) NOT NULL,
    ultimo_nome VARCHAR(255) NOT NULL,
    data_nascimento DATE NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    telefone VARCHAR(20)
);

CREATE TABLE IF NOT EXISTS administradores (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome_de_usuario VARCHAR(255) NOT NULL UNIQUE,
    senha VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS cursos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL UNIQUE,
    descricao TEXT,
    data_inicio DATE NOT NULL,
    data_fim DATE NOT NULL
);

CREATE TABLE IF NOT EXISTS matriculas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    estudante_id BIGINT NOT NULL,
    curso_id BIGINT NOT NULL,
    data_matricula DATE NOT NULL,
    FOREIGN KEY (estudante_id) REFERENCES estudantes(id),
    FOREIGN KEY (curso_id) REFERENCES cursos(id),
    UNIQUE (estudante_id, curso_id)
);

CREATE TABLE IF NOT EXISTS categoria_tarefas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL UNIQUE
);

INSERT INTO categoria_tarefas (nome) VALUES
('PESQUISA'),
('PRÁTICA'),
('ASSISTIR_VIDEOAULA');

CREATE TABLE IF NOT EXISTS tarefas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    data DATE NOT NULL,
    categoria_id BIGINT NOT NULL,
    descricao TEXT,
    tempo_gasto TIME NOT NULL,
    estudante_id BIGINT NOT NULL,
    curso_id BIGINT NOT NULL,
    FOREIGN KEY (categoria_id) REFERENCES categoria_tarefas(id),
    FOREIGN KEY (estudante_id) REFERENCES estudantes(id),
    FOREIGN KEY (curso_id) REFERENCES cursos(id)
);

