-- 05_transacoes.sql

-- 1) Sucesso: pagar um gasto de 100 da conta 1 (saldo 200)
BEGIN;
UPDATE contas SET saldo = saldo - 100 WHERE id = 1;
INSERT INTO lancamentos (conta_id, categoria_id, descricao, valor, tipo, status)
VALUES (1, 1, 'Mercado', 100.00, 'DESPESA', 'PAGO');
COMMIT;
SELECT saldo FROM contas WHERE id = 1;   -- 100.00

-- 2) Falha: pagar 500 com saldo de 100
BEGIN;
UPDATE contas SET saldo = saldo - 500 WHERE id = 1;   -- ERRO: viola o CHECK (saldo >= 0)
ROLLBACK;
SELECT saldo FROM contas WHERE id = 1;   -- continua 100.00