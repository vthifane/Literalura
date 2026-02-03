# 📚 LiterAlura — Catálogo de Livros com Gutendex

Projeto: **LiterAlura**

---

## 📌 Sobre o projeto:

O **LiterAlura** é uma aplicação Java que permite buscar livros a partir da **API Gutendex** (Project Gutenberg), armazenar os dados em um banco de dados relacional e consultar essas informações por meio de um **menu interativo no terminal**.

O sistema foi desenvolvido seguindo boas práticas de programação e organização de código, utilizando **Spring Boot**, **JPA/Hibernate** e **PostgreSQL**, com foco em persistência de dados e separação de responsabilidades.

O projeto trabalha com:

- consumo de API externa
- persistência de dados em banco
- relacionamento entre entidades (Autor ↔ Livro)
- consultas filtradas
- interação via console

---

## ⚙️ Funcionalidades:

✔️ Buscar livro pelo título usando a API Gutendex  
✔️ Cadastrar livros e autores automaticamente no banco de dados  
✔️ Evitar duplicidade de livros e autores  
✔️ Listar todos os livros registrados  
✔️ Listar todos os autores registrados  
✔️ Listar autores vivos em um determinado ano  
✔️ Listar livros por idioma (pt, en, es, fr)  
✔️ Menu interativo via terminal  
✔️ Validação de entradas do usuário

---

## 🌍 Idiomas disponíveis para busca:

- **pt** — Português
- **en** — Inglês
- **es** — Espanhol
- **fr** — Francês

---

## 🗂️ Estrutura do Projeto:

O projeto foi organizado em pacotes bem definidos:

- **model** → entidades e records (Livro, Autor, DadosLivro, DadosAutor)
- **repository** → interfaces JPA para acesso ao banco
- **service** → consumo da API e conversão de dados
- **principal** → menu e interação com o usuário
- **config** → configurações da aplicação

---

## 🛠️ Tecnologias e Ferramentas Utilizadas:

- ☕ **Java 21**
- 🌱 **Spring Boot**
- 🗄️ **Spring Data JPA / Hibernate**
- 🐘 **PostgreSQL**
- 🌐 **API Gutendex**
- 📦 **Jackson**
- 🧩 **Maven**
- 🖥️ **Terminal / Console**
- 🧠 **Programação Orientada a Objetos (POO)**

---

## 🗄️ Banco de Dados:

- Banco relacional **PostgreSQL**
- Relacionamento:
    - Um **Autor** pode ter vários **Livros**
- Criação e atualização automática das tabelas via:

```properties
spring.jpa.hibernate.ddl-auto=update
