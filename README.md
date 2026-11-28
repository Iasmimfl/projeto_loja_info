# API Produtos - Loja de Informática

API REST desenvolvida em Spring Boot com persistência em PostgreSQL para gerenciamento de produtos de uma loja de informática.

## Disciplina e Instituição
- **Curso:** Tecnologia em Análise e Desenvolvimento de Sistemas (ADS)
- **Disciplina:** Programação para Internet II (ADS.24)
- **Instituição:** Instituto Federal do Piauí (IFPI) - Campus Corrente
- **Professor:** Prof. Dr. Misael Costa Júnior

## Integrantes
- Iasmim Ferreira de Lima
- Karine Rodrigues Fialho

## Tecnologias Utilizadas
- Java
- Spring Boot (Spring Web, Spring Data JPA)
- PostgreSQL
- Maven

## Funcionalidades Concluídas
- Migração da persistência de H2 para PostgreSQL (`produtosdb`).
- Cadastro de produtos (`POST /produtos`).
- Listagem completa de produtos (`GET /produtos`).
- Consulta de produto por ID com tratamento de erro 404 (`GET /produtos/{id}`).
- Atualização de produto existente (`PUT /produtos/{id}`).
- Exclusão de produto com retorno HTTP 204 e validação 404 (`DELETE /produtos/{id}`).
- Personalização da entidade `Produto` para o contexto de loja de informática com os atributos `marca`, `modelo` e `quantidade`.
- Consultas extras de estoque baixo (`GET /produtos/estoque-baixo`) e busca por nome (`GET /produtos/busca?nome=`).

## Endpoints Principais

| Método | Endpoint | Descrição |
| :--- | :--- | :--- |
| `POST` | `/produtos` | Cadastra um novo produto |
| `GET` | `/produtos` | Lista todos os produtos cadastrados |
| `GET` | `/produtos/{id}` | Busca um produto pelo ID |
| `PUT` | `/produtos/{id}` | Atualiza os dados de um produto |
| `DELETE` | `/produtos/{id}` | Remove um produto pelo ID |
| `GET` | `/produtos/estoque-baixo` | Lista produtos com quantidade menor que 5 |
| `GET` | `/produtos/busca?nome=` | Busca produtos pelo nome |

## Como Executar
1. Crie o banco de dados `produtosdb` no PostgreSQL.
2. Configure o usuário e senha em `src/main/resources/application.properties`.
3. Execute a aplicação:
   ```bash
   ./mvnw spring-boot:run
   
