-- 03_indices.sql
-- Mostre o plano antes e depois de criar os índices:
EXPLAIN SELECT * FROM lancamentos WHERE conta_id = 1;

CREATE INDEX idx_lancamentos_conta ON lancamentos (conta_id);
CREATE INDEX idx_lancamentos_data_status ON lancamentos (data, status);

EXPLAIN SELECT * FROM lancamentos WHERE conta_id = 1;
EXPLAIN SELECT * FROM lancamentos WHERE data >= '2026-12-01' AND status = 'PAGO';