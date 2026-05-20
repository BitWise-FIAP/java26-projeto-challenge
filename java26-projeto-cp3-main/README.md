# Pedro Gaspar Fernandes Ferrari - RM: 554887
# Enrico Ricarte Rodrigues - RM: 558571
# Victor Freire - RM: 556191



# 🚗 AutoEscola 3ESPF API

API REST desenvolvida com Java e Spring Boot para gerenciamento de instrutores e alunos de uma autoescola.  
O sistema realiza operações de cadastro, listagem e atualização de dados utilizando integração com banco MySQL.

---

# 📚 Tecnologias Utilizadas

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- MySQL
- Flyway
- Maven
- Postman

---

# ⚙️ Funcionalidades

## 👨‍🏫 Instrutores
- Cadastro de instrutores
- Listagem de instrutores
- Atualização de instrutores
- Especialidades por categoria
- Controle de status ativo/inativo

## 👨‍🎓 Alunos
- Cadastro de alunos
- Listagem de alunos
- Atualização de alunos
- Persistência no banco de dados

## 📍 Endereço
- Cadastro de endereço completo
- Associação de endereço aos instrutores/alunos
- Validação de UF e CEP

---

# 🗂️ Estrutura do Projeto

```bash
src
└── main
    ├── java
    │   └── br.com.fiap3espf.autoescola3espf
    │       ├── controller
    │       │   ├── HealthCheckController.java
    │       │   ├── InstrutorController.java
    │       │   └── AlunoController.java
    │       │
    │       ├── domain
    │       │   ├── cliente
    │       │   ├── endereco
    │       │   └── funcionario
    │       │
    │       ├── infra
    │       │
    │       └── AutoEscola3EspfApplication.java
    │
    └── resources
        ├── application.properties
        ├── static
        ├── templates
        └── db.migration
```

---

# 🛠️ Configuração do Banco de Dados

O projeto utiliza MySQL para persistência dos dados.

## application.properties

```properties
spring.application.name=AutoEscola3ESPF

server.port=8085

spring.datasource.url=jdbc:mysql://localhost:3306/autoescola3espf
spring.datasource.username=root
spring.datasource.password=fiap
```

---

# ▶️ Como Executar o Projeto

## 1️⃣ Iniciar o MySQL Server

Certifique-se de que o serviço MySQL esteja rodando.

---

## 2️⃣ Criar o banco de dados

```sql
CREATE DATABASE autoescola3espf;
```

---

## 3️⃣ Executar o projeto

Via Maven:

```bash
mvn spring-boot:run
```

Ou execute diretamente pela IDE.

---

# 🔄 Flyway Migration

O projeto utiliza Flyway para controle de versões do banco de dados.

## Localização das migrations

```bash
src/main/resources/db.migration
```

## Exemplos de migrations

```bash
V1__create-table-funcionarios.sql
V2__alter-table-instrutores-add-column-telefone.sql
V3__alter-table-instrutores-add-column-ativo.sql
V2__create-table-clientes.sql
```

---

# 📡 Endpoints da API

## 👨‍🏫 Instrutores

### ➕ Cadastrar Instrutor

```http
POST /instrutores
```

### 📋 Listar Instrutores

```http
GET /instrutores
```

### 🔍 Buscar Instrutor por ID

```http
GET /instrutores/{id}
```

### ✏️ Atualizar Instrutor

```http
PUT /instrutores
```

---

## 👨‍🎓 Alunos

### ➕ Cadastrar Aluno

```http
POST /alunos
```

### 📋 Listar Alunos

```http
GET /alunos
```

### ✏️ Atualizar Aluno

```http
PUT /alunos
```

---

# 📌 Exemplo JSON - Cadastro de Instrutor

```json
{
  "nome": "Carlos Henrique",
  "email": "carlos@email.com",
  "telefone": "11999999999",
  "cnh": "123456789",
  "especialidade": "CARROS",
  "endereco": {
    "logradouro": "Av Paulista",
    "numero": "1000",
    "complemento": "Sala 10",
    "bairro": "Centro",
    "cidade": "São Paulo",
    "uf": "SP",
    "cep": "01310-100"
  }
}
```

---

# 📌 Exemplo JSON - Atualização de Instrutor

```json
{
  "id": 1,
  "nome": "Carlos Henrique Atualizado",
  "telefone": "11988888888"
}
```

---

# 🧪 Testes da API

Os testes da API podem ser realizados utilizando o Postman.

## Exemplo de URL Base

```http
http://localhost:8085
```

---

# 💾 Banco de Dados

## Visualizar tabelas

```sql
USE autoescola3espf;

SHOW TABLES;
```

---

## Visualizar dados dos instrutores

```sql
SELECT * FROM instrutores;
```

---

## Visualizar dados dos alunos

```sql
SELECT * FROM alunos;
```

---

# 🧱 Conceitos Utilizados

- REST API
- Controllers
- DTOs / Records
- Validação com Jakarta Validation
- JPA / Hibernate
- Flyway Migration
- Persistência com MySQL
- Arquitetura em camadas

