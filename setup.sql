CREATE DATABASE gestaoprojetos;

-- Usar o banco
\c gestaoprojetos;

-- Tabela de usuários
CREATE TABLE usuarios (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    cpf VARCHAR(14),
    email VARCHAR(100),
    cargo VARCHAR(50),
    login VARCHAR(50),
    senha VARCHAR(50),
    perfil VARCHAR(20)
);

-- Tabela de projetos
CREATE TABLE projetos (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    descricao TEXT,
    data_inicio DATE,
    status VARCHAR(20),
    gerente_id INT REFERENCES usuarios(id)
);

-- Tabela de equipes
CREATE TABLE equipes (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(100),
    descricao TEXT
);

-- Tabela de Membros 

CREATE TABLE equipe_membros (
    equipe_id INT REFERENCES equipes(id),
    usuario_id INT REFERENCES usuarios(id),
    PRIMARY KEY (equipe_id, usuario_id)
);