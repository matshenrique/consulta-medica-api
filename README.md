# Consulta Médica API

API simples em TypeScript e Express para gerenciar agendamentos de consultas médicas.

## O que a API faz

A aplicação permite:

- criar um novo agendamento de consulta;
- listar todos os agendamentos cadastrados.

## Tecnologias

- Node.js
- TypeScript
- Express
- PostgreSQL
- pg
- dotenv

## Estrutura do projeto

- src/server.ts: inicializa o servidor Express
- src/routes.ts: define as rotas da API
- src/controllers/AppointmentController.ts: contém a lógica de criação e listagem de consultas
- src/database/db.ts: configuração da conexão com o PostgreSQL

## Endpoints

### POST /appointments
Cria um novo agendamento.

Body esperado:

```json
{
  "patient_name": "Maria Silva",
  "doctor_name": "Dr. João Pereira",
  "appointment_date": "2026-07-22T10:00:00"
}
```

### GET /appointments
Retorna a lista de agendamentos cadastrados.

## Variáveis de ambiente

A aplicação utiliza um arquivo .env para configurar a conexão com o banco de dados. Exemplo:

```env
DB_USER=seu_usuario
DB_HOST=localhost
DB_NAME=consulta_medica
DB_PASSWORD=sua_senha
DB_PORT=5432
```

## Como rodar localmente

1. Instale as dependências:

```bash
npm install
```

2. Crie um arquivo .env com as variáveis acima.

3. Inicie o servidor:

```bash
npx ts-node-dev src/server.ts
```

## Observações

- O projeto espera que a tabela appointments exista no banco PostgreSQL.
- Nunca suba o arquivo .env para o Git, pois ele contém dados sensíveis de conexão.
