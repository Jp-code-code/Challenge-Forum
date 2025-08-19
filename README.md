# Forum API (Spring Boot + JWT + PostgreSQL)

API REST de fórum de perguntas focada em **tópicos** (CRUD completo), com **validações**, **autenticação/autorização via JWT** e **banco relacional PostgreSQL** com migrações (Flyway).

## Tecnologias
- Java 17, Spring Boot 3.3
- Spring Web, Validation, Data JPA, Security (JWT)
- PostgreSQL + Flyway
- Maven

## Rodando
1. **Banco de dados** (Docker):
   ```bash
   docker compose up -d
   ```
2. **Aplicação**:
   ```bash
   ./mvnw spring-boot:run
   ```
   ou
   ```bash
   mvn spring-boot:run
   ```

> Ajuste o `security.jwt.secret` no `application.properties` para um segredo forte (>=32 chars).

## Endpoints principais
- `POST /api/auth/register` — cria usuário e já retorna **JWT**
- `POST /api/auth/login` — retorna **JWT**
- `GET /api/topics` — lista tópicos (**público**)
- `GET /api/topics/{id}` — detalha tópico (**público**)
- `POST /api/topics` — cria tópico (**autenticado**)
- `PUT /api/topics/{id}` — atualiza tópico (**autenticado**)
- `DELETE /api/topics/{id}` — remove tópico (**autenticado**)

### Exemplo (cURL)
```bash
# Registrar
curl -sX POST http://localhost:8080/api/auth/register   -H "Content-Type: application/json"   -d '{"name":"João","email":"joao@example.com","password":"Secreta123"}'

# Login
TOKEN=$(curl -sX POST http://localhost:8080/api/auth/login   -H "Content-Type: application/json"   -d '{"email":"joao@example.com","password":"Secreta123"}' | jq -r .token)

# Criar tópico
curl -sX POST http://localhost:8080/api/topics   -H "Authorization: Bearer $TOKEN"   -H "Content-Type: application/json"   -d '{"title":"Como usar Spring Boot?","message":"Alguém teria um guia introdutório?"}'
```

## Regras de negócio & validações
- **Título**: 4–120 caracteres, obrigatório
- **Mensagem**: 10–5000 caracteres, obrigatória
- **Status**: `OPEN` (padrão) ou `CLOSED`
- **Criação**: apenas usuários autenticados
- **Atualização/Exclusão**: autenticado (regra simples). Você pode evoluir p/ verificar autor.

## Estrutura de pastas (resumo)
```
src
 └─ main
     ├─ java/com/example/forum
     │   ├─ config
     │   ├─ controller
     │   ├─ domain
     │   ├─ dto
     │   ├─ exception
     │   ├─ repository
     │   ├─ security
     │   └─ service
     └─ resources
         ├─ application.properties
         └─ db/migration/V1__init.sql
```

## Observações
- Flyway cria as tabelas e insere roles (`USER`, `ADMIN`).
- `spring.jpa.hibernate.ddl-auto=validate` garante que o schema está em linha com as entidades.
- Para seed de usuários, use o endpoint `/api/auth/register`.
- Para restringir edição/exclusão ao **autor**, adicione verificação no `TopicService` e/ou `@PreAuthorize`.
- Para testes, adicione `spring-boot-starter-test` (já incluso) e crie testes em `src/test/java`.
