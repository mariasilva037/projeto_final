\# Controle de Gastos



Sistema de controle de gastos pessoais: banco de dados PostgreSQL, API REST em Spring Boot e front em Next.js.



\- \*\*Front online:\*\* https://projeto-final-gamma-sable.vercel.app

\- \*\*API online:\*\* https://controle-gastos-api-tygm.onrender.com/lancamentos

\- \*\*Swagger:\*\* https://controle-gastos-api-tygm.onrender.com/swagger-ui/index.html



> A API roda no plano gratuito do Render e "dorme" com inatividade.

> A primeira requisição pode levar cerca de 50 segundos.



\## Arquitetura



Front (Next.js, Vercel) -> API REST (Spring Boot, Render) -> PostgreSQL (Render)



A API usa camadas: controller, service, repository, model, dto e exception (tratamento global de erros).



\## Modelo de dados



\- `usuarios`: quem usa o sistema (email único)

\- `contas`: onde o dinheiro está, com saldo (CHECK saldo >= 0)

\- `categorias`: tipos de gasto

\- `lancamentos`: gastos e receitas, com valor, data e status (PAGO ou PENDENTE)



\## Scripts SQL (pasta `scripts/`)



Executar nesta ordem:



1\. `01\_ddl.sql`: criação das tabelas, PK, FK, NOT NULL, UNIQUE e CHECK

2\. `02\_dml.sql`: dados de teste (5 registros por tabela principal)

3\. `03\_indices.sql`: índices e EXPLAIN antes e depois

4\. `04\_seguranca.sql`: usuários admin e analista, e o DELETE negado

5\. `05\_transacoes.sql`: transação com COMMIT e teste de falha com ROLLBACK



Observação: as senhas dos usuários de `04\_seguranca.sql` são apenas de teste.



\## Como rodar localmente



1\. Crie o banco `controle\_gastos` no PostgreSQL e execute os scripts 01 e 02.

2\. Defina as variáveis `BD\_USUARIO` e `BD\_SENHA` e rode a API:

&#x20;  `./mvnw spring-boot:run` (na pasta `controle-gastos`, Java 21).

3\. Em outro terminal, na pasta `front`: `npm install` e `npm run dev`.



Nenhuma senha ou chave fica no código: o acesso ao banco vem de variáveis de ambiente.



\## Evidências (Coloque aqui os prints)



\- EXPLAIN antes e depois dos índices

\- DELETE do analista com `permission denied`

\- Transação com ROLLBACK e saldo intacto

\- Front funcionando



\## Reflexão



\*\*Qual é o impacto de criar índices em excesso em um banco de dados?\*\*



Índices aceleram a leitura, mas cada um precisa ser atualizado a cada INSERT, UPDATE e DELETE, o que deixa a escrita mais lenta, e ainda ocupam espaço em disco. Por isso só devem existir os que atendem consultas frequentes.



\*\*Por que o princípio do menor privilégio é fundamental para a segurança?\*\*



Cada usuário deve ter só as permissões de que precisa. Assim, um erro ou um acesso indevido causa um dano limitado. Neste projeto, o analista só consegue ler os dados e não consegue apagar nada, o que evita desastres como a exclusão acidental de lançamentos.

