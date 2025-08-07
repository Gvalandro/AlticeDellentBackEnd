# Labseq Service

Serviço REST em Quarkus para calcular valores da sequência labseq. Endpoint: `/labseq/{n}` (retorna JSON com n e o valor l(n)).



## Como Rodar Localmente
1. Clone o repo e entre na pasta.
2. Rode `mvn clean compile quarkus:dev`.
3. Acesse http://localhost:8080/labseq/5 (exemplo: retorna {"n":5,"value":"1"}).
4. Para testes: `mvn test`.


## Notas
- Cache usa HashMap
- Para n=100000, roda em <10s 
- Swagger: http://localhost:8080/q/swagger-ui.

