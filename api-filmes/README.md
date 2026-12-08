# API de Filmes

API REST para cadastrar, listar, buscar, atualizar e excluir filmes, desenvolvida com **Java 21** e **Spring Boot**.

## Tecnologias

- Java 21
- Spring Boot (Web MVC, Data JPA, Validation)
- H2 (banco em memória, padrão) e PostgreSQL (perfil `postgres`)
- Maven
- JUnit 5 e MockMvc (testes de integração)

## Arquitetura

O projeto é organizado em camadas:

```
controllers/   → recebe as requisições HTTP (FilmeController)
services/      → regras de negócio (FilmeServices)
repositories/  → acesso a dados com Spring Data JPA (FilmeRepository)
models/        → entidade JPA com validações (Filme)
exceptions/    → exceções da aplicação e tratamento global de erros
```

Regras de negócio:

- Não é permitido cadastrar dois filmes com o mesmo título (sem diferenciar maiúsculas e minúsculas).
- O ano de lançamento deve ser a partir de 1895, e a nota, entre 0 e 10.
- Os erros voltam em JSON padronizado, com o status HTTP correto (400, 404 ou 409).

## Endpoints

| Método | Rota               | Descrição                 | Resposta de sucesso |
|--------|--------------------|---------------------------|---------------------|
| POST   | `/api/filmes`      | Cadastra um filme         | 201 Created         |
| GET    | `/api/filmes`      | Lista todos os filmes     | 200 OK              |
| GET    | `/api/filmes/{id}` | Busca um filme pelo id    | 200 OK              |
| PUT    | `/api/filmes/{id}` | Atualiza um filme         | 200 OK              |
| DELETE | `/api/filmes/{id}` | Exclui um filme           | 204 No Content      |

### Exemplo de cadastro

```bash
curl -X POST http://localhost:8080/api/filmes \
  -H "Content-Type: application/json" \
  -d '{"titulo": "Matrix", "diretor": "Lana e Lilly Wachowski", "anoLancamento": 1999, "genero": "Ficção científica", "nota": 9.0}'
```

### Exemplo de erro de validação (400)

```json
{
  "timestamp": "2026-12-08T12:00:00Z",
  "status": 400,
  "erro": "Dados inválidos.",
  "campos": {
    "titulo": "O título do filme é obrigatório"
  }
}
```

## Como executar

Pré-requisito: JDK 21 ou superior.

```bash
# Com banco H2 em memória
./mvnw spring-boot:run
```

No Windows, use `mvnw.cmd spring-boot:run`. A API sobe em `http://localhost:8080`, e o console do H2 fica em `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:catalogodb`).

Para usar PostgreSQL, crie o banco `filmes` e rode com o perfil `postgres`:

```bash
DB_USER=postgres DB_PASSWORD=sua_senha ./mvnw spring-boot:run -Dspring-boot.run.profiles=postgres
```

## Testes

```bash
./mvnw test
```

Os testes de integração cobrem cadastro, título duplicado, validação, listagem, busca por id, atualização, exclusão e o retorno 404.
