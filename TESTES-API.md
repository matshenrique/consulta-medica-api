# 🧪 Testes da API no Postman / Insomnia

Base URL: `http://localhost:8080`
Em todas as requisições com corpo, use o header `Content-Type: application/json`.

> As datas abaixo são futuras em relação a 17/12/2026. Se for testar mais tarde, ajuste `dataConsulta` para uma data atual ou futura.

---

## 1. Cadastrar consulta

**POST** `/consultas`

```json
{
  "nomePaciente": "Maria da Silva",
  "cpf": "12345678901",
  "nomeMedico": "Dr. João Pereira",
  "especialidade": "Cardiologia",
  "dataConsulta": "2027-01-20",
  "horarioConsulta": "14:30",
  "descricao": "Consulta de rotina",
  "status": "AGENDADA"
}
```

**Resposta:** `201 Created`

```json
{
  "id": 1,
  "nomePaciente": "Maria da Silva",
  "cpf": "12345678901",
  "nomeMedico": "Dr. João Pereira",
  "especialidade": "Cardiologia",
  "dataConsulta": "2027-01-20",
  "horarioConsulta": "14:30",
  "descricao": "Consulta de rotina",
  "status": "AGENDADA"
}
```

Cadastre uma segunda consulta para testar a listagem:

```json
{
  "nomePaciente": "Carlos Souza",
  "cpf": "987.654.321-00",
  "nomeMedico": "Dra. Ana Lima",
  "especialidade": "Dermatologia",
  "dataConsulta": "2027-02-05",
  "horarioConsulta": "09:00",
  "descricao": "Avaliação de manchas na pele"
}
```

(sem `status`, a consulta é criada como `AGENDADA`)

---

## 2. Listar todas as consultas

**GET** `/consultas` (sem corpo)

**Resposta:** `200 OK`

```json
[
  {
    "id": 1,
    "nomePaciente": "Maria da Silva",
    "cpf": "12345678901",
    "nomeMedico": "Dr. João Pereira",
    "especialidade": "Cardiologia",
    "dataConsulta": "2027-01-20",
    "horarioConsulta": "14:30",
    "descricao": "Consulta de rotina",
    "status": "AGENDADA"
  },
  {
    "id": 2,
    "nomePaciente": "Carlos Souza",
    "cpf": "987.654.321-00",
    "nomeMedico": "Dra. Ana Lima",
    "especialidade": "Dermatologia",
    "dataConsulta": "2027-02-05",
    "horarioConsulta": "09:00",
    "descricao": "Avaliação de manchas na pele",
    "status": "AGENDADA"
  }
]
```

---

## 3. Buscar consulta por ID

**GET** `/consultas/1` (sem corpo)

**Resposta:** `200 OK` com a consulta de id 1.

---

## 4. Atualizar consulta

**PUT** `/consultas/1`

```json
{
  "nomePaciente": "Maria da Silva",
  "cpf": "12345678901",
  "nomeMedico": "Dr. João Pereira",
  "especialidade": "Cardiologia",
  "dataConsulta": "2027-01-22",
  "horarioConsulta": "10:00",
  "descricao": "Consulta remarcada",
  "status": "REALIZADA"
}
```

**Resposta:** `200 OK` com os dados atualizados.

---

## 5. Excluir consulta

**DELETE** `/consultas/2` (sem corpo)

**Resposta:** `204 No Content` (corpo vazio)

---

## 6. Buscar um ID inexistente

**GET** `/consultas/999`

**Resposta:** `404 Not Found`

```json
{
  "timestamp": "2026-12-17T23:50:00.123",
  "status": 404,
  "erro": "Not Found",
  "mensagem": "Consulta não encontrada com id 999"
}
```

O mesmo 404 ocorre em `PUT /consultas/999` e `DELETE /consultas/999`.

---

## 7. Cadastrar com campos inválidos

### 7.1 Vários campos inválidos

**POST** `/consultas`

```json
{
  "nomePaciente": "",
  "cpf": "",
  "nomeMedico": "",
  "especialidade": "Cardiologia",
  "dataConsulta": "2020-01-01",
  "horarioConsulta": null
}
```

**Resposta:** `400 Bad Request`

```json
{
  "timestamp": "2026-12-17T23:50:00.123",
  "status": 400,
  "erro": "Bad Request",
  "mensagem": "Dados inválidos na requisição",
  "campos": {
    "nomePaciente": "O nome do paciente é obrigatório",
    "cpf": "O CPF é obrigatório",
    "nomeMedico": "O nome do médico é obrigatório",
    "dataConsulta": "A data da consulta não pode ser anterior à data atual",
    "horarioConsulta": "O horário da consulta é obrigatório"
  }
}
```

(a ordem dos campos e a mensagem extra de formato do CPF vazio podem variar)

### 7.2 Status inválido

```json
{
  "nomePaciente": "Maria da Silva",
  "cpf": "12345678901",
  "nomeMedico": "Dr. João Pereira",
  "especialidade": "Cardiologia",
  "dataConsulta": "2027-01-20",
  "horarioConsulta": "14:30",
  "status": "PENDENTE"
}
```

**Resposta:** `400 Bad Request` com a mensagem explicando os valores aceitos (`AGENDADA`, `REALIZADA` ou `CANCELADA`).

### 7.3 ID não numérico

**GET** `/consultas/abc` → `400 Bad Request`
