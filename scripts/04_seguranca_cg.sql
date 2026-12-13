-- 04_seguranca.sql
CREATE USER admin_gastos    WITH PASSWORD 'admin123';
CREATE USER analista_gastos WITH PASSWORD 'analista123';

GRANT SELECT, INSERT, UPDATE, DELETE ON ALL TABLES IN SCHEMA public TO admin_gastos;
GRANT USAGE, SELECT ON ALL SEQUENCES IN SCHEMA public TO admin_gastos;
GRANT SELECT ON ALL TABLES IN SCHEMA public TO analista_gastos;

-- Teste: o analista consegue ler, mas não apagar
SET ROLE analista_gastos;
SELECT * FROM lancamentos;
DELETE FROM lancamentos WHERE id = 1;   -- ERRO: permission denied
RESET ROLE;