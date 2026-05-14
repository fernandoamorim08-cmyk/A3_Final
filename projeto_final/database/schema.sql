-- =============================================================
-- Sistema de Consultas Médicas
-- Script de criação do banco de dados MySQL
-- Execute este arquivo uma única vez antes de rodar o sistema
-- =============================================================

-- Cria o banco caso não exista
CREATE DATABASE IF NOT EXISTS sistema_consultas
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE sistema_consultas;

-- -------------------------------------------------------------
-- Tabela: consultas
-- Armazena todas as consultas médicas agendadas
-- -------------------------------------------------------------
CREATE TABLE IF NOT EXISTS consultas (
    id         INT AUTO_INCREMENT PRIMARY KEY,
    nome       VARCHAR(100) NOT NULL          COMMENT 'Nome/título da consulta',
    horario    DATETIME     NOT NULL          COMMENT 'Data e hora da consulta',
    categoria  VARCHAR(50)  NOT NULL          COMMENT 'Ex: Rotina, Urgência',
    pac_nome   VARCHAR(100) NOT NULL          COMMENT 'Nome do paciente',
    pac_email  VARCHAR(100) NOT NULL          COMMENT 'Email do paciente',
    pac_cpf    VARCHAR(14)  NOT NULL          COMMENT 'CPF do paciente',
    pac_idade  INT          NOT NULL          COMMENT 'Idade do paciente',
    med_nome   VARCHAR(100) NOT NULL          COMMENT 'Nome do médico',
    med_email  VARCHAR(100) NOT NULL          COMMENT 'Email do médico',
    confirmada BOOLEAN      DEFAULT FALSE     COMMENT 'Se a consulta foi confirmada',
    cancelada  BOOLEAN      DEFAULT FALSE     COMMENT 'Se a consulta foi cancelada',
    criado_em  TIMESTAMP    DEFAULT CURRENT_TIMESTAMP COMMENT 'Data de criação do registro'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- -------------------------------------------------------------
-- Dados de exemplo (opcional — remova se não quiser)
-- -------------------------------------------------------------
INSERT INTO consultas (nome, horario, categoria, pac_nome, pac_email, pac_cpf, pac_idade, med_nome, med_email, confirmada, cancelada)
VALUES
    ('Consulta Geral',    '2026-06-10 10:00:00', 'Rotina',   'Ana Silva',    'ana@email.com',    '111.222.333-44', 25, 'Dr. João',   'joao@email.com',   FALSE, FALSE),
    ('Consulta Retorno',  '2026-06-12 14:00:00', 'Retorno',  'Carlos Souza', 'carlos@email.com', '222.333.444-55', 40, 'Dra. Maria', 'maria@email.com',  TRUE,  FALSE),
    ('Consulta Urgência', '2026-06-08 08:00:00', 'Urgência', 'Beatriz Lima', 'bea@email.com',    '333.444.555-66', 32, 'Dr. João',   'joao@email.com',   FALSE, TRUE);
