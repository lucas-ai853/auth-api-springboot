#  Auth API - Spring Boot

API REST para autenticação de usuários com cadastro, login e operações CRUD completas.

---

##  Tecnologias utilizadas

* Java
* Spring Boot
* Spring Data JPA (Hibernate)
* Banco de dados H2 (em memória)
* BCrypt (criptografia de senha)

---

##  Funcionalidades

* Cadastro de usuários
* Login com validação de senha
* Listagem de usuários
* Atualização de usuário (email e senha)
* Exclusão de usuário
* Validação de email único
* Senhas armazenadas com criptografia
* API retorna respostas em JSON

---

##  Regras de negócio

* Não permite cadastro com email duplicado
* Senhas são criptografadas antes de serem salvas
* A senha não é retornada nas respostas da API

---

##  Pré-requisitos

Antes de rodar o projeto, você precisa ter instalado:

* Java 17 ou superior
* Maven (ou usar o Maven Wrapper incluído no projeto)
* Git (opcional, mas recomendado)

---

##  Como executar o projeto (PASSO A PASSO)

###  1. Clonar o repositório

```bash
git clone https://github.com/Lucas-AI853/auth-api-springboot.git
```

---

###  2. Acessar a pasta do projeto

```bash
cd auth-api-springboot
```

---

###  3. Rodar a aplicação

#### Opção 1 (recomendado - usando Maven Wrapper)

```bash
./mvnw spring-boot:run
```

#### Opção 2 (se tiver Maven instalado)

```bash
mvn spring-boot:run
```

---

###  4. Acessar a API

A aplicação estará disponível em:

```text
http://localhost:8080
```

---

##  Como testar a API (Postman ou similar)

###  Cadastro de usuário

**POST** `/auth/register`

```json
{
  "email": "teste@email.com",
  "password": "123"
}
```

---

###  Login

**POST** `/auth/login`

```json
{
  "email": "teste@email.com",
  "password": "123"
}
```

---

###  Listar usuários

**GET** `/auth/users`

---

###  Atualizar usuário

**PUT** `/auth/users/{id}`

```json
{
  "email": "novo@email.com",
  "password": "123456"
}
```

---

###  Deletar usuário

**DELETE** `/auth/users/{id}`

---

## Banco de dados

* Utiliza **H2 (em memória)**
* Os dados são apagados ao reiniciar a aplicação
* Ideal para testes e desenvolvimento

---

##  Possível evolução

Este projeto pode ser facilmente adaptado para:

* MySQL
* PostgreSQL
* Implementação de autenticação com JWT
* Deploy em nuvem

---

##  Estrutura do projeto

```text
src/
 ├── controller
 ├── service
 ├── repository
 ├── model
 ├── dto
 ├── exception
 └── config
```

---

##  Autor

Lucas Magri.
