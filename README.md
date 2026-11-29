# 🍔 CheGô API

API REST desenvolvida com **Java e Spring Boot** para gerenciamento de clientes, restaurantes e produtos de uma plataforma de delivery.

## 🚀 Tecnologias utilizadas

- Java
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Docker

## 📌 Endpoints

**URL base:**
```text
https://chegoapi.onrender.com/clientes
```

> Os endpoints abaixo são uma proposta de padronização para a API. Ajuste os caminhos conforme os `@RequestMapping` definidos nos seus controllers.

---

## 👤 Cliente

Endpoints responsáveis pelo gerenciamento dos clientes.

| Método | Endpoint | Descrição |
|---|---|---|
| GET | `/clientes` | Listar todos os clientes |
| GET | `/clientes/{id}` | Buscar cliente por ID |
| POST | `/clientes` | Cadastrar novo cliente |
| PUT | `/clientes/{id}` | Atualizar cliente |
| DELETE | `/clientes/{id}` | Excluir cliente |

### Exemplo de cadastro

**POST** `/clientes`

```json
{
  "nome": "Gabriel",
  "email": "gabriel@email.com",
  "senha": "123456"
}
```

---

## 🏪 Restaurante

Endpoints responsáveis pelo gerenciamento dos restaurantes.

| Método | Endpoint | Descrição |
|---|---|---|
| GET | `/restaurantes` | Listar todos os restaurantes |
| GET | `/restaurantes/{id}` | Buscar restaurante por ID |
| POST | `/restaurantes` | Cadastrar novo restaurante |
| PUT | `/restaurantes/{id}` | Atualizar restaurante |
| DELETE | `/restaurantes/{id}` | Excluir restaurante |

### Exemplo de cadastro

**POST** `/api/restaurantes`

```json
{
  "nome": "Pizzaria do Bairro",
  "email": "contato@pizzaria.com",
  "telefone": "11999999999"
}
```

---

## 🍕 Produto

Endpoints responsáveis pelo gerenciamento completo dos produtos disponíveis nos restaurantes.

| Método | Endpoint | Descrição |
|---|---|---|
| GET | `/produtos` | Listar todos os produtos |
| GET | `/produtos/{id}` | Buscar produto por ID |
| POST | `/produtos` | Cadastrar novo produto |
| PUT | `/produtos/{id}` | Atualizar produto |
| DELETE | `/produtos/{id}` | Excluir produto |

### Exemplo de cadastro

**POST** `/api/produtos`

```json
{
  "nome": "Pizza de Calabresa",
  "descricao": "Pizza de calabresa com queijo",
  "preco": 39.90,
  "disponivel": true
}
```

---

## 📖 Métodos HTTP

| Método | Finalidade |
|---|---|
| GET | Consultar dados |
| POST | Criar um novo registro |
| PUT | Atualizar um registro existente |
| DELETE | Remover um registro |

## 📊 Códigos de resposta HTTP

| Código | Descrição |
|---|---|
| 200 OK | Requisição realizada com sucesso |
| 201 Created | Registro criado com sucesso |
| 204 No Content | Registro excluído com sucesso |
| 400 Bad Request | Dados inválidos na requisição |
| 404 Not Found | Registro não encontrado |
| 500 Internal Server Error | Erro interno do servidor |


```bash
git clone https://github.com/SEU-USUARIO/CheGo-API.git
```

---

Desenvolvido como projeto de aprendizado e prática de desenvolvimento de APIs REST com Spring Boot.
