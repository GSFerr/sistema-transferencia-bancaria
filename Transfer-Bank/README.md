
---
Transfer-Bank (Serviço de Autenticação)

```markdown
# 🔐 Transfer-Bank — Serviço de Autenticação

Este microserviço é responsável pela autenticação de usuários no sistema de transferência bancária. Ele emite tokens JWT para acesso seguro aos demais serviços da arquitetura.

---

## 🚀 Tecnologias Utilizadas

- **Java 17**
- **Spring Boot**
- **Spring Security**
- **JWT (JSON Web Token)**
- **Maven**
- **JPA / Hibernate**
- **H2 / PostgreSQL** (dependendo do ambiente)
- **JUnit / Mockito** (para testes)

---

## 📦 Funcionalidades

- Registro de novos usuários (`POST /users/register`)
- Autenticação e geração de token JWT (`POST /users/login`)
- Validação de credenciais
- Integração com o API Gateway via token
- Testes unitários e de integração

---

## 📁 Estrutura de Diretórios

```
src/
├── main/
│   ├── java/br/com/transfer_bank/
│   │   ├── controller/
│   │   ├── service/
│   │   ├── repository/
│   │   ├── domain/
│   │   ├── dto/
│   │   └── config/
│   └── resources/
│       ├── application.yml
│       └── static/
└── test/
└── java/br/com/transfer_bank/
├── controller/
└── service/
```

---

## 🔐 Segurança

- Tokens JWT são assinados com chave secreta definida em `application.yml`
- Middleware no API Gateway valida o token antes de encaminhar requisições
- Senhas são armazenadas com hash seguro (BCrypt)

---

## 🧪 Testes

- Testes unitários para serviços e controladores
- Testes de integração com autenticação real
- Arquivo `application-test.yml` para ambiente de testes

---

## ⚙️ Como rodar localmente

```bash
# Clonar o repositório
git clone https://github.com/seu-usuario/sistema-transferencia-bancaria.git

# Acessar o diretório do serviço
cd Transfer-Bank

# Rodar com Maven
./mvnw spring-boot:run
```

---

## 📌 Endpoints

| Método | Rota             | Descrição                     |
|--------|------------------|-------------------------------|
| POST   | `/users/register`| Criação de novo usuário       |
| POST   | `/users/login`   | Autenticação e geração de JWT |

---

## 📄 Licença

Este projeto está sob a licença MIT. Veja o arquivo `LICENSE` para mais detalhes.

---

## 👨‍💻 Autor

Gilson — Desenvolvedor Backend  
Rio Claro, SP — Brasil
```