-- 01_ddl.sql
-- Antes: CREATE DATABASE gastos_db; e conecte nele.

CREATE TABLE usuarios (
    id     BIGSERIAL PRIMARY KEY,
    nome   VARCHAR(120) NOT NULL,
    email  VARCHAR(150) NOT NULL UNIQUE
);

CREATE TABLE contas (
    id          BIGSERIAL PRIMARY KEY,
    usuario_id  BIGINT        NOT NULL REFERENCES usuarios (id),
    nome        VARCHAR(80)   NOT NULL,
    saldo       NUMERIC(12,2) NOT NULL DEFAULT 0 CHECK (saldo >= 0)
);

CREATE TABLE categorias (
    id    BIGSERIAL PRIMARY KEY,
    nome  VARCHAR(80) NOT NULL UNIQUE
);

CREATE TABLE lancamentos (
    id            BIGSERIAL PRIMARY KEY,
    conta_id      BIGINT        NOT NULL REFERENCES contas (id),
    categoria_id  BIGINT        NOT NULL REFERENCES categorias (id),
    descricao     VARCHAR(150)  NOT NULL,
    valor         NUMERIC(12,2) NOT NULL CHECK (valor > 0),
    tipo          VARCHAR(10)   NOT NULL,
    status        VARCHAR(10)   NOT NULL DEFAULT 'PENDENTE',
    data          DATE          NOT NULL DEFAULT CURRENT_DATE
);