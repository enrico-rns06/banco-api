# Banco API

API REST de um sistema bancário simplificado, desenvolvida na disciplina de **Back End com Java e Spring** (Análise e Desenvolvimento de Sistemas).

## Sobre o projeto

O projeto foi criado para aplicar na prática os conceitos de API REST, arquitetura em camadas, persistência de dados e validação. Ele evoluiu aula a aula: do projeto vazio gerado no Spring Initializr até um CRUD completo de contas e clientes, com tratamento padronizado de erros.

## Funcionalidades

- CRUD completo de **Contas** (titular, saldo)
- CRUD completo de **Clientes** (nome, e-mail, CPF)
- Validação de entrada (campos obrigatórios, saldo não negativo, e-mail e CPF válidos)
- Respostas de erro padronizadas: `404` para recurso inexistente e `400` com a mensagem do campo inválido
- O CPF é armazenado, mas **nunca retornado** pela API
- Documentação interativa com Swagger UI em `/swagger-ui.html`

## Tecnologias

Java 25 · Spring Boot 4.1 · Spring Web · Spring Data JPA · Hibernate · Flyway · H2 (em memória) · Bean Validation · springdoc-openapi (Swagger UI) · Maven

## Arquitetura

```
Cliente HTTP → Controller → Service → Repository → Banco
                   ↕
               DTO / Mapper
```

```
src/main/java/br/edu/escola/
├── controller/   recebe a requisição HTTP e devolve a resposta
├── service/      regras de negócio
├── repository/   acesso ao banco (Spring Data JPA)
├── modelo/       entidades JPA
├── dto/          contratos de entrada e saída da API
├── mapper/       conversão Entity <-> DTO
├── config/       configuração da documentação OpenAPI (Swagger)
└── exception/    exceções de domínio e tratador global de erros
```

## Como executar

Pré-requisitos: Java 17 ou superior e Git.

```bash
git clone https://github.com/enrico-rns06/banco-api.git
cd banco-api
./mvnw spring-boot:run
```

A API sobe em `http://localhost:8080`.
A documentação interativa (Swagger UI) fica em `http://localhost:8080/swagger-ui.html`.
O console do H2 fica em `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:testdb`, usuário `sa`, senha vazia).

## Demonstração

**Documentação interativa (Swagger UI)**

![Swagger UI](docs/swagger.png)

**Criação de uma conta (201 Created)**

![POST /contas](docs/post-conta.png)

**Erro de validação (400 Bad Request)**

![Erro de validação](docs/erro-validacao.png)

## Endpoints

### Contas

| Método | Rota | Descrição | Status |
|---|---|---|---|
| GET | `/contas` | Lista todas as contas | 200 |
| GET | `/contas/{id}` | Busca uma conta | 200 / 404 |
| POST | `/contas` | Cria uma conta | 201 / 400 |
| PUT | `/contas/{id}` | Atualiza uma conta | 200 / 400 / 404 |
| DELETE | `/contas/{id}` | Remove uma conta | 204 / 404 |

### Clientes

| Método | Rota | Descrição | Status |
|---|---|---|---|
| GET | `/clientes` | Lista todos os clientes | 200 |
| GET | `/clientes/{id}` | Busca um cliente | 200 / 404 |
| POST | `/clientes` | Cria um cliente | 201 / 400 |
| PUT | `/clientes/{id}` | Atualiza um cliente | 200 / 400 / 404 |
| DELETE | `/clientes/{id}` | Remove um cliente | 204 / 404 |

## Exemplos

**Criar conta**

```http
POST /contas
Content-Type: application/json

{ "titular": "Enrico Reno", "saldo": 500.00 }
```

```json
{ "id": 3, "titular": "Enrico Reno", "saldo": 500.00 }
```

**Erro de validação**

```json
{
  "timestamp": "2026-11-26T10:42:13Z",
  "status": 400,
  "error": "Bad Request",
  "message": "titular: não deve estar em branco"
}
```

**Recurso inexistente**

```json
{
  "timestamp": "2026-11-26T10:39:15Z",
  "status": 404,
  "error": "Not Found",
  "message": "Conta 99 não encontrada"
}
```

## Decisões de projeto

- **Injeção de dependência pelo construtor:** campos `final`, código mais testável e dependências explícitas.
- **DTOs separados da Entity:** a API não expõe a estrutura do banco nem dados sensíveis (o CPF fica de fora das respostas).
- **Migrations com Flyway** (`ddl-auto=none`): a estrutura do banco é versionada e rastreável, como o código.
- **`BigDecimal` para valores monetários:** evita erros de arredondamento de `double`.
- **Tratamento global de erros** com `@RestControllerAdvice`: respostas consistentes em toda a API.

## Limitações e próximos passos

- Dados em memória (H2): somem ao reiniciar a aplicação
- Sem autenticação, vínculo entre cliente e conta, depósito ou transferência
- Interface web (planejada)

## Autor

Enrico Reno · [github.com/enrico-rns06](https://github.com/enrico-rns06)