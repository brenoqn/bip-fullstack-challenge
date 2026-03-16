# Desafio Fullstack Integrado

Este repositório entrega uma solução em camadas:

- `db/`: scripts SQL de referência (`schema.sql` e `seed.sql`)
- `ejb-module/`: lógica de transferência (EJB)
- `backend-module/`: API Spring Boot (CRUD + transferência)
- `frontend/`: app Angular consumindo a API
- `docs/`: descrição do desafio e critérios

## Como rodar (modo dev, reprodutível)

### 1) Backend (Spring Boot + H2 em memória)

Pré-requisitos:
- Java 17

Rodar:

```bash
./mvnw -pl backend-module spring-boot:run
```

O backend sobe em `http://localhost:8080` e inicializa automaticamente o banco H2 em memória executando:
- `backend-module/src/main/resources/schema.sql`
- `backend-module/src/main/resources/seed.sql`

Console do H2:
- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:bip`
- usuário: `sa`
- senha: (vazia)

Swagger UI:
- URL: `http://localhost:8080/swagger-ui/index.html`

### 2) Frontend (Angular)

Pré-requisitos:
- Node.js (LTS recomendado)

Rodar:

```bash
cd frontend
npm install
npm start
```

O `npm start` usa proxy local (`frontend/proxy.conf.json`) para encaminhar `/api/*` para `http://localhost:8080`, evitando CORS em desenvolvimento.

## Endpoints da API

Base path: `/api/v1/beneficios`

- `GET /api/v1/beneficios`: lista benefícios
- `GET /api/v1/beneficios/{id}`: busca benefício por id
- `POST /api/v1/beneficios`: cria benefício
- `PUT /api/v1/beneficios/{id}`: atualiza benefício
- `DELETE /api/v1/beneficios/{id}`: remove benefício
- `POST /api/v1/beneficios/transfer`: transfere valor entre benefícios

Payload de transferência:

```json
{
  "fromId": 1,
  "toId": 2,
  "amount": 10.00
}
```

## Testes

Executar testes (inclui testes de integração do backend com H2):

```bash
./mvnw -B test
```

