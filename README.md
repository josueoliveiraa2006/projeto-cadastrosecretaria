# Projeto Integrador - Gerenciamento de Alunos

Este é um projeto simples de **gerenciamento de alunos**, desenvolvido em **Java com Spring Boot**, usando **MySQL** como banco de dados e **HTML/CSS/JS** para o front-end.

---

## Tecnologias utilizadas

- Java 21
- Spring Boot 4.0.2
- Spring Data JPA
- MySQL 8
- HTML / CSS / JavaScript
- Maven

---

## Funcionalidades

- Listar todos os alunos
- Cadastrar novos alunos

---

## Estrutura do Projeto

projeto-integrador/
├─ src/main/java/.../controller/AlunoController.java
├─ src/main/java/.../model/Aluno.java
├─ src/main/java/.../repository/AlunoRepository.java
├─ src/main/resources/static/index.html
├─ src/main/resources/static/_css/estilo.css
├─ src/main/resources/static/js/script.js
├─ pom.xml
└─ README.md

- **Controller**: endpoints da API REST (`/alunos`)  
- **Model**: entidade Aluno  
- **Repository**: interface de acesso ao banco de dados  
- **Static**: front-end (HTML, CSS, JS)

---

## Pré-requisitos

- Java 21 instalado  
- Maven instalado  
- MySQL instalado e rodando

---

## Configuração do Banco de Dados

1. Crie o banco no MySQL:

sql
CREATE DATABASE databasepi;
Configure usuário e senha no arquivo src/main/resources/application.properties:

spring.datasource.url=jdbc:mysql://localhost:3306/databasepi?useSSL=false&serverTimezone=UTC
spring.datasource.username=SEU_NOME
spring.datasource.password=SUA_SENHA

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect

Clone o repositório:
git clone https://github.com/SEU_USUARIO/projeto-integrador.git
cd projeto-integrador

Inicie a aplicação

mvn spring-boot:run
Testando a aplicação
Listar todos os alunos

A lista de alunos aparece automaticamente na página ao carregar.

Cada aluno exibe:

ID

Nome

Idade

Curso

Email

Cadastrar novo aluno

Preencha o formulário no front-end com:

Nome

Idade

Curso

Email

Clique em Cadastrar

Uma mensagem de sucesso aparecerá, e o novo aluno será listado automaticamente.

Observações

Certifique-se de que o MySQL esteja rodando antes de iniciar a aplicação.

Altere usuário e senha no application.properties caso necessário.

O projeto pode ser testado diretamente no navegador sem precisar de Postman.
