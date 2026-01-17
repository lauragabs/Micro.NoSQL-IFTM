# Programação Backend para Microsserviços 🚀

**IFTM - 2025/2**

## 📚 Sobre

Desenvolvimento de APIs REST com Spring Boot e MongoDB utilizando arquitetura de microsserviços.

## 🛠️ Tecnologias

- Java 17
- Spring Boot 3.5.x + Spring Data MongoDB
- MongoDB (local/Atlas)
- Maven, Lombok, Jakarta Validation

## 📂 Estrutura

```
├── start-example/         # Projeto inicial - CRUD básico
├── relacionamentos/       # Exemplos de relacionamentos MongoDB
└── prova1/
    └── relacionamentos-mongodb/
        ├── userapi/       # API Usuários (8080)
        ├── product-api/   # API Produtos (8081)
        ├── shopping-api/  # API Compras (8082)
        └── test-postman/  # Coleções Postman
```

## 🚀 Executar

```bash
# Iniciar MongoDB
net start MongoDB

# Executar projeto
cd [pasta-do-projeto]
mvn spring-boot:run
```

**Sistema de Microsserviços:** Execute os 3 serviços em terminais diferentes.

## 🔧 Configuração

```properties
spring.application.name=nome-da-api
server.port=8080
spring.data.mongodb.uri=mongodb://localhost:27017
spring.data.mongodb.database=nome-do-banco
```

## 📝 Testes

Importe as collections Postman da pasta `test-postman/` para testar as APIs.

---

**Laura - IFTM 2025/2**