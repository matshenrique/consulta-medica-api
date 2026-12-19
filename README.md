# 🏥 consulta-medica

API REST para **gerenciamento de consultas médicas**, desenvolvida com **Java 25** e **Spring Boot**, com operações CRUD completas e banco de dados **H2 em memória** (nada para instalar).

## 🎯 Objetivo

Praticar o desenvolvimento backend com Java e Spring Boot aplicando arquitetura em camadas, DTOs, validação com Bean Validation, tratamento centralizado de exceções e persistência com JPA.

## 🛠️ Tecnologias

| Tecnologia | Uso |
|---|---|
| Java 25 | Linguagem |
| Spring Boot 3.5 | Framework |
| Spring Web | Endpoints REST |
| Spring Data JPA | Persistência |
| Bean Validation | Validação dos dados de entrada |
| H2 Database | Banco em memória |
| Lombok | Redução de código repetitivo |
| Maven | Gerenciamento de dependências |

## 📦 Dependências (pom.xml)

- `spring-boot-starter-web`
- `spring-boot-starter-data-jpa`
- `spring-boot-starter-validation`
- `h2` (runtime)
- `lombok` (optional)
- `spring-boot-starter-test` (test)

## 📁 Estrutura de pastas

```
consulta-medica/
├── pom.xml
├── README.md
├── TESTES-API.md
└── src/main/
    ├── java/com/consultamedica/
    │   ├── ConsultaMedicaApplication.java
    │   ├── controller/
    │   │   └── ConsultaController.java
    │   ├── service/
    │   │   └── ConsultaService.java
    │   ├── repository/
    │   │   └── ConsultaRepository.java
    │   ├── model/
    │   │   └── Consulta.java
    │   ├── dto/
    │   │   ├── ConsultaRequestDTO.java
    │   │   └── ConsultaResponseDTO.java
    │   ├── enums/
    │   │   └── StatusConsulta.java
    │   └── exception/
    │       ├── ResourceNotFoundException.java
    │       └── GlobalExceptionHandler.java
    └── resources/
        └── application.properties
```

## ▶️ Como executar

Pré-requisitos: **JDK 25** e **Maven 3.9+** instalados.

```bash
git clone https://github.com/SEU-USUARIO/consulta-medica.git
cd consulta-medica
mvn spring-boot:run
```

A API ficará disponível em `http://localhost:8080`.

## 🗄️ Console do H2

1. Com a aplicação rodando, acesse `http://localhost:8080/h2-console`
2. Preencha:
   - **JDBC URL:** `jdbc:h2:mem:consulta_db`
   - **User Name:** `sa`
   - **Password:** *(vazio)*
3. Clique em **Connect** e consulte a tabela `CONSULTAS`.

> Os dados ficam na memória e são apagados quando a aplicação é encerrada.

## 🔗 Endpoints

| Método | Endpoint | Funcionalidade | Sucesso |
|---|---|---|---|
| POST | `/consultas` | Cadastrar consulta | 201 Created |
| GET | `/consultas` | Listar todas as consultas | 200 OK |
| GET | `/consultas/{id}` | Buscar consulta por ID | 200 OK |
| PUT | `/consultas/{id}` | Atualizar consulta | 200 OK |
| DELETE | `/consultas/{id}` | Excluir consulta | 204 No Content |

Erros: **400** (dados inválidos), **404** (consulta inexistente) e **500** (erro interno).

## ✅ Regras de negócio

- Nome do paciente, CPF, nome do médico e especialidade são obrigatórios.
- Data e horário da consulta são obrigatórios.
- A data não pode ser anterior à data atual (e, se for hoje, o horário não pode já ter passado).
- O status deve ser `AGENDADA`, `REALIZADA` ou `CANCELADA` (padrão no cadastro: `AGENDADA`).
- Buscar, atualizar ou excluir um ID inexistente retorna **404**.

## 📨 Exemplos de requisição

### POST /consultas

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

### Resposta (201 Created)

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

### Resposta de erro de validação (400)

```json
{
  "timestamp": "2026-12-17T23:50:00",
  "status": 400,
  "erro": "Bad Request",
  "mensagem": "Dados inválidos na requisição",
  "campos": {
    "nomePaciente": "O nome do paciente é obrigatório"
  }
}
```

Mais exemplos (todas as operações e erros) em [TESTES-API.md](TESTES-API.md).

## 📄 Licença

Projeto para fins de estudo e portfólio.
