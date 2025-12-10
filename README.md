# 📚 API de Gerenciamento de Livros

Este projeto é uma API RESTful para gerenciamento de livros, desenvolvida como parte da atividade de Persistência de Dados. O sistema permite criar, listar, atualizar e remover livros (CRUD), utilizando boas práticas de Programação Orientada a Objetos e persistência com ORM.

## 🚀 Tecnologias Utilizadas

* **Java 21**
* **Spring Boot 3** (Framework Web)
* **Spring Data JPA** (Persistência/ORM)
* **H2 Database** (Banco de dados em memória)
* **Maven** (Gerenciador de dependências)

## 🛠️ Como Rodar o Projeto

### Pré-requisitos
* Java JDK 21 instalado
* Maven instalado (opcional, pois o projeto possui o wrapper `mvnw`)

### Passos
1.  Clone o repositório:
    ```bash
    git clone [https://github.com/SEU-USUARIO/NOME-DO-REPO.git](https://github.com/SEU-USUARIO/NOME-DO-REPO.git)
    ```
2.  Acesse a pasta do projeto e execute:
    ```bash
    ./mvnw spring-boot:run
    ```
3.  A API estará disponível em: `http://localhost:8080`

## 🔗 Endpoints da API

A rota base da API é `/api/livros`.

| Método | Rota | Descrição |
| :--- | :--- | :--- |
| **GET** | `/api/livros` | Lista todos os livros cadastrados |
| **GET** | `/api/livros/{id}` | Busca um livro específico pelo ID |
| **POST** | `/api/livros` | Cadastra um novo livro |
| **PUT** | `/api/livros/{id}` | Atualiza os dados de um livro existente |
| **DELETE** | `/api/livros/{id}` | Remove um livro do banco de dados |

### Exemplo de JSON (Corpo da Requisição)

```json
{
  "titulo": "O Senhor dos Anéis",
  "autor": "J.R.R. Tolkien",
  "isbn": "978-3-16-148410-0",
  "anoPublicacao": 1954,
  "disponivel": true
}

```

---
## 🗄️ Banco de Dados (H2 Console)

Como o projeto utiliza o banco H2 em memória, você pode acessar o console de gerenciamento através do navegador enquanto a aplicação estiver rodando.

* **URL de Acesso:** `http://localhost:8080/h2-console`
* **JDBC URL:** `jdbc:h2:mem:biblioteca`
* **User Name:** `sa`
* **Password:** *(deixe em branco)*

## 📋 Estrutura do Projeto

O projeto segue a arquitetura em camadas (MVC) para organizar o código:

* **Model:** Entidade `Livro` (Responsável pelo Mapeamento ORM e estrutura dos dados).
* **Repository:** Interface `LivroRepository` (Responsável pelo acesso ao banco de dados via JPA).
* **Controller:** Classe `LivroController` (Responsável por expor os Endpoints da API).
