# 📚 API Biblioteca - Spring Boot Security & JWT

Este projeto foi desenvolvido como um laboratório prático e um template arquitetural pessoal focado em **Spring Boot 3**.

> **💡 Nota sobre o Código-Fonte:**
> Este repositório contém comentários didáticos intencionais espalhados pelas classes (especialmente em `SecurityConfigurations`, `SecurityFilter` e `TratadorDeErros`). O objetivo é que este código sirva como um material de consulta rápida, documentando o meu raciocínio e o passo a passo da implementação de segurança e arquitetura em camadas.

## 🛠️ Tecnologias e Práticas Aplicadas
* Java 17+ e Spring Boot 3
* Spring Security com Autenticação Stateless (Token JWT)
* Autorização Baseada em Cargos (RBAC - Role-Based Access Control)
* Tratamento Global de Exceções (`@RestControllerAdvice`)
* Arquitetura em Camadas (Controller -> Service -> Repository)
* Spring Data JPA / Hibernate
* Paginação de Resultados