-- 02_dml.sql
INSERT INTO usuarios (nome, email) VALUES
('Ana Souza',     'ana@email.com'),
('Carlos Lima',   'carlos@email.com'),
('Beatriz Alves', 'beatriz@email.com'),
('João Pereira',  'joao@email.com'),
('Paula Ramos',   'paula@email.com');

INSERT INTO contas (usuario_id, nome, saldo) VALUES
(1, 'Carteira', 200.00),
(1, 'Banco',    1500.00),
(2, 'Carteira', 50.00),
(3, 'Banco',    3000.00),
(4, 'Carteira', 30.00);

INSERT INTO categorias (nome) VALUES
('Alimentação'), ('Transporte'), ('Lazer'), ('Saúde'), ('Moradia');

INSERT INTO lancamentos (conta_id, categoria_id, descricao, valor, tipo, status, data) VALUES
(1, 1, 'Almoço',   25.00,  'DESPESA', 'PAGO',     '2026-12-01'),
(1, 2, 'Ônibus',   12.50,  'DESPESA', 'PAGO',     '2026-12-02'),
(2, 5, 'Aluguel',  900.00, 'DESPESA', 'PENDENTE', '2026-12-10'),
(2, 3, 'Cinema',   40.00,  'DESPESA', 'PAGO',     '2026-12-05'),
(3, 4, 'Farmácia', 35.00,  'DESPESA', 'PENDENTE', '2026-12-11'),
(4, 1, 'Mercado',  250.00, 'DESPESA', 'PAGO',     '2026-12-08');