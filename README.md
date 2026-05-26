# 📚 Library API - Gerenciamento de Autores e Livros

Esta é uma API RESTful desenvolvida em **Java com Spring Boot**, construída para aplicar conceitos fundamentais e avançados de Back-end e persistência de dados.

## 🛠️ Tecnologias Utilizadas
* **Java 17+**
* **Spring Boot 3**
* **Spring Data JPA / Hibernate** (Mapeamento Objeto-Relacional)
* **PostgreSQL** (Banco de dados blindado com variáveis de ambiente)
* **Insomnia** (Testes de API)

## 💡 Conceitos Aplicados

Este projeto não é apenas um CRUD simples. Ele foi arquitetado focando em segurança, performance e boas práticas do mercado:

* **Relacionamentos JPA (`@OneToMany` / `@ManyToOne`):** Modelagem estruturada entre Autores e Livros.
* **Padrão DTO (Data Transfer Object):** Implementação de `Records` do Java para blindar as Entidades do banco de dados, evitando o *LazyInitializationException* e Loops Infinitos de serialização.
* **Validações de Entrada:** Uso do `Jakarta Validation` (`@NotBlank`, `@NotNull`, `@Valid`) para garantir a integridade dos dados.
* **Tratamento Global de Exceções:** Implementação de `@RestControllerAdvice` para interceptar erros e devolver mensagens JSON limpas.
* **Paginação de Dados (`@PageableDefault`):** Rotas de listagem otimizadas para retornar páginas de dados, escalando a performance.

## 📌 Endpoints Principais

| Método | Rota | Descrição |
|---|---|---|
| `POST` | `/autores` | Cadastra um novo autor. |
| `GET` | `/autores` | Lista autores de forma paginada (com seus respectivos livros). |
| `POST` | `/livros` | Cadastra um novo livro associado a um autor existente. |
| `GET` | `/livros` | Lista livros ordenados por título. |