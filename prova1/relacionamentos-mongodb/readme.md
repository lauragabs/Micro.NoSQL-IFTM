# Microservices - MongoDB Relationships

Sistema de microserviços desenvolvido em Spring Boot com MongoDB para gerenciamento de usuários, produtos e compras.

## 📋 Arquitetura

O projeto é composto por três microserviços independentes:

- **user-api** (porta 8080) - Gerenciamento de usuários
- **product-api** (porta 8081) - Gerenciamento de produtos e categorias
- **shopping-api** (porta 8082) - Gerenciamento de compras

## 🚀 Tecnologias

- Java 17
- Spring Boot 3.5.7
- MongoDB Atlas
- Maven
- Lombok
- Jakarta Validation

## 📦 Product API

### Estrutura

```
product-api/
├── src/main/java/com/laura/api/product/product_api/
│   ├── controllers/
│   │   ├── ProductController.java
│   │   └── CategoryController.java
│   ├── models/
│   │   ├── Product.java
│   │   ├── Category.java
│   │   └── dto/
│   │       ├── ProductDTO.java
│   │       └── CategoryDTO.java
│   ├── repositories/
│   │   ├── ProductRepository.java
│   │   └── CategoryRepository.java
│   ├── services/
│   │   ├── ProductService.java
│   │   └── CategoryService.java
│   └── ProductApiApplication.java
└── src/main/resources/
    └── application.properties
```

### Endpoints - Products (`/product`)

| Método | Endpoint                                  | Descrição                     |
| ------ | ----------------------------------------- | ----------------------------- |
| GET    | `/product`                                | Lista todos os produtos       |
| GET    | `/product/{id}`                           | Busca produto por ID          |
| GET    | `/product/identifier/{productIdentifier}` | Busca por identificador único |
| POST   | `/product`                                | Cria novo produto             |
| PUT    | `/product/{id}`                           | Atualiza produto              |
| DELETE | `/product/{id}`                           | Remove produto                |

### Endpoints - Categories (`/category`)

| Método | Endpoint         | Descrição                 |
| ------ | ---------------- | ------------------------- |
| GET    | `/category`      | Lista todas as categorias |
| GET    | `/category/{id}` | Busca categoria por ID    |
| POST   | `/category`      | Cria nova categoria       |
| PUT    | `/category/{id}` | Atualiza categoria        |
| DELETE | `/category/{id}` | Remove categoria          |

### Modelo de Dados - Product

```json
{
  "id": "string",
  "productIdentifier": "string",
  "nome": "string",
  "descricao": "string",
  "preco": 0.0,
  "category": {
    "id": "string",
    "nome": "string"
  }
}
```

## 🛒 Shopping API

### Estrutura

```
shopping-api/
├── src/main/java/com/laura/api/shopping/shopping_api/
│   ├── controllers/
│   │   └── ShopController.java
│   ├── models/
│   │   ├── Shop.java
│   │   ├── Item.java
│   │   └── dto/
│   │       ├── ShopDTO.java
│   │       ├── ItemDTO.java
│   │       └── ReportDTO.java
│   ├── repositories/
│   │   └── ShopRepository.java
│   ├── services/
│   │   └── ShopService.java
│   └── ShoppingApiApplication.java
└── src/main/resources/
    └── application.properties
```

### Endpoints (`/shopping`)

| Método | Endpoint                                | Descrição              | Parâmetros                         |
| ------ | --------------------------------------- | ---------------------- | ---------------------------------- |
| GET    | `/shopping`                             | Lista todas as compras | -                                  |
| GET    | `/shopping/{id}`                        | Busca compra por ID    | -                                  |
| POST   | `/shopping`                             | Cria nova compra       | Body: ShopDTO                      |
| GET    | `/shopping/shopByUser`                  | Busca por usuário      | `userIdentifier`                   |
| GET    | `/shopping/shopByDate`                  | Busca por período      | `startDate`, `endDate`             |
| GET    | `/shopping/product/{productIdentifier}` | Busca por produto      | -                                  |
| GET    | `/shopping/search`                      | Busca com filtros      | `startDate`, `endDate`, `minValue` |
| GET    | `/shopping/report`                      | Relatório por data     | `startDate`, `endDate`             |

### Modelo de Dados - Shop

```json
{
  "id": "string",
  "userIdentifier": "string",
  "date": "2025-11-27T12:00:00",
  "items": [
    {
      "productIdentifier": "string",
      "price": 0.0
    }
  ],
  "total": 0.0
}
```

**Observações:**

- O campo `date` é gerado automaticamente no momento da criação
- O campo `total` é calculado automaticamente somando os preços dos itens
- Validações aplicadas: `userIdentifier` e `items` são obrigatórios

## 👤 User API

### Estrutura

```
userapi/
├── src/main/java/com/laura/userapi/
│   ├── controller/
│   │   └── UserController.java
│   ├── models/
│   │   ├── User.java
│   │   └── dto/
│   │       └── UserDTO.java
│   ├── repository/
│   │   └── UserRepository.java
│   ├── service/
│   │   └── UserService.java
│   └── UserapiApplication.java
└── src/main/resources/
    └── application.properties
```

### Endpoints (`/user`)

| Método | Endpoint     | Descrição               |
| ------ | ------------ | ----------------------- |
| GET    | `/user`      | Lista todos os usuários |
| GET    | `/user/{id}` | Busca usuário por ID    |
| POST   | `/user`      | Cria novo usuário       |
| PUT    | `/user/{id}` | Atualiza usuário        |
| DELETE | `/user/{id}` | Remove usuário          |

## ⚙️ Configuração

### Banco de Dados

Todas as APIs utilizam MongoDB Atlas. Para configurar:

1. Crie um arquivo `.env` na raiz do projeto (já está no `.gitignore`):

```env
MONGODB_URI=mongodb+srv://seu_usuario:sua_senha@cluster.mongodb.net/
```

### Testes

Os testes podem ser executados via Postman Collections disponíveis no projeto:

- `product-api - tests.postman_collection.json`
- `user-api - tests.postman_collection.json`
- `shopping-api - tests.postman_collection.json`
