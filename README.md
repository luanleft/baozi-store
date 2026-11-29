# Baozi Store - API REST

API REST simples para o controle de **clientes, produtos e pedidos** da Baozi Store, uma pequena loja que vende pãozinho chinês.

Trabalho da disciplina **Desenvolvimento Web Back-End** (UNINTER).

## Tecnologias

- Java 17
- Spring Boot 3.5
- Spring Data JPA
- Bean Validation
- Banco de dados relacional: H2 (padrão) ou MySQL
- Maven
- Postman (testes)

## Estrutura do projeto

```
src/main/java/com/baozi/store
├── BaoziStoreApplication.java
├── model        -> entidades JPA (Cliente, Produto, Pedido)
├── repository   -> interfaces Spring Data JPA
├── controller   -> endpoints REST (e tratamento de erros)
└── dto          -> corpo de entrada do pedido (PedidoRequest)
```

## Como executar

Pré-requisitos: JDK 17 ou superior e Maven (ou uma IDE como IntelliJ, que já inclui o Maven).

```bash
mvn spring-boot:run
```

Ou execute a classe `BaoziStoreApplication` direto pela IDE.

A API sobe em `http://localhost:8080`.

## Banco de dados

Por padrão o projeto usa o **H2 em arquivo** (`./data/baozidb`), então não é preciso instalar nada. As tabelas são criadas automaticamente pelo Hibernate (`ddl-auto=update`).

Console do H2: `http://localhost:8080/h2-console`
JDBC URL: `jdbc:h2:file:./data/baozidb` | usuário: `sa` | senha: (vazia)

Para usar **MySQL**, comente o bloco do H2 e descomente o bloco do MySQL em `src/main/resources/application.properties`, informando sua senha.

## Entidades

**Cliente**

| Campo | Tipo |
|-------|------|
| id | Long |
| nome | String |
| clienteDesde | LocalDate (se não informado, usa a data de hoje) |

**Produto**

| Campo | Tipo |
|-------|------|
| id | Long |
| nome | String |
| preco | BigDecimal |
| estoque | Boolean |

**Pedido**

| Campo | Tipo |
|-------|------|
| id | Long |
| cliente | Cliente (coluna `cliente_id`) |
| produto | Produto (coluna `produto_id`) |
| quantidade | Integer |

Relacionamentos: um cliente faz vários pedidos; um produto é vendido em vários pedidos.

## Endpoints

Para cada entidade (`/clientes`, `/produtos`, `/pedidos`):

| Método | Caminho | Descrição | Status de sucesso |
|--------|---------|-----------|-------------------|
| POST | `/{entidade}` | criar | 201 Created |
| GET | `/{entidade}/{id}` | consultar por ID | 200 OK |
| GET | `/{entidade}` | listar todos | 200 OK |
| DELETE | `/{entidade}/{id}` | apagar | 204 No Content |

Outros retornos:
- `404 Not Found` quando o id não existe.
- `400 Bad Request` quando o corpo é inválido (ex.: nome em branco).
- `409 Conflict` ao tentar apagar um cliente ou produto que já tem pedidos. Apague o pedido primeiro.

## Exemplos de requisição (JSON)

**POST /clientes**
```json
{ "nome": "SeuNome123456" }
```

**POST /produtos**
```json
{ "nome": "Baozi de Carne", "preco": 8.50, "estoque": true }
```

**POST /pedidos** (use os ids retornados nas criações anteriores)
```json
{ "clienteId": 1, "produtoId": 1, "quantidade": 3 }
```

Resposta do pedido:
```json
{
  "id": 1,
  "cliente": { "id": 1, "nome": "SeuNome123456", "clienteDesde": "2026-11-29" },
  "produto": { "id": 1, "nome": "Baozi de Carne", "preco": 8.50, "estoque": true },
  "quantidade": 3
}
```
