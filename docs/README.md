# 💳 Benefício Transfer API

Implementação de um **sistema fullstack para gestão e transferência de benefícios**, desenvolvido como solução para o desafio **Fullstack Integrado**.

O projeto demonstra arquitetura em camadas com:

- persistência relacional
- regras de negócio isoladas
- API REST
- frontend Angular
- controle de concorrência

# 🧠 Arquitetura
Frontend (Angular)
↓
Backend (Spring Boot REST API)
↓
EJB Module (Business Rules)
↓
Database (H2)

# 📦 Estrutura do Projeto
```bash
bip-fullstack-challenge

db/
schema.sql
seed.sql

ejb-module/
regras de negócio
controle de concorrência

backend-module/
API REST
CRUD de benefícios
endpoint de transferência

frontend/
interface Angular

docs/
documentação do desafio
```

# 🚀 Tecnologias

## Backend

- Java 17
- Spring Boot
- Spring Data JPA
- Jakarta EJB
- H2 Database
- Maven
- Swagger / OpenAPI

## Frontend

- Angular
- TypeScript
- HttpClient
- Bootstrap

# ⚙️ Como executar

## 1️⃣ Clonar projeto

```bash
git clone https://github.com/brenoqn/bip-fullstack-challenge
cd bip-fullstack-challenge
```

## 2️⃣ Rodar backend
```bash
./mvnw spring-boot:run -pl backend-module
```

API disponível em:
```bash
http://localhost:8080
```
Swagger:
```bash
http://localhost:8080/swagger-ui/index.html
```
Console H2:
```bash
http://localhost:8080/h2-console
```

Configuração H2:
```bash
JDBC URL: jdbc:h2:mem:bip
User: sa
Password:
```

## 3️⃣ Rodar frontend
```bash
cd frontend
npm install
npm start
```
Aplicação:
```bash
http://localhost:4200
```

# 🧪 Testes

Rodar testes automatizados:
```bash
./mvnw test
```

Cobertura inclui:
 - CRUD de benefícios
 - transferência válida
 - saldo insuficiente
 - validação de regras de negócio

# 📡 API
Criar benefício
```bash
POST /api/v1/beneficios
```
Exemplo:
```bash
{
  "nome": "Benefício A",
  "descricao": "Benefício teste",
  "valor": 1000,
  "ativo": true
}
```
Listar benefícios
```bash
GET /api/v1/beneficios
```
Buscar benefício por ID
```bash
GET /api/v1/beneficios/{id}
``` 
Atualizar benefício
```bash
PUT /api/v1/beneficios/{id}
```
Remover benefício
```bash
DELETE /api/v1/beneficios/{id}
```
Transferir valor
```bash
POST /api/v1/beneficios/transfer
```
Exemplo:
```bash
{
  "fromId": 1,
  "toId": 2,
  "amount": 100
}
```

❌ Exemplo de erro
```bash
{
  "status": 422,
  "error": "Saldo insuficiente"
}
```

# 🔐 Regras de negócio

 A transferência de benefícios possui proteção contra inconsistência:
  - validação de saldo
  - validação de parâmetros
  - pessimistic locking
  - optimistic locking (@Version)
  - transações atômicas

 Isso evita problemas como:
  - lost updates
  - saldo negativo
  - race conditions
  - inconsistência de dados

📊 Destaques da implementação
 - arquitetura em camadas
 - isolamento das regras de negócio no EJB
 - API REST documentada com Swagger
 - testes automatizados
 - controle de concorrência
 - frontend integrado com a API
