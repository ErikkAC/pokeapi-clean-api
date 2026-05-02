# PokeAPI Clean API

Portfolio-grade REST API built with Spring Boot on top of [PokeAPI](https://pokeapi.co/).

This repository is a clean rebuild of an early learning project. The goal is to show production-minded backend practices: layered architecture, typed DTOs, external API isolation, validation, caching, persistence, tests and CI.

## Features

- Search Pokemon by name.
- Get Pokemon details by name or ID.
- Store favorite Pokemon in an H2 database.
- Cache PokeAPI responses with Caffeine.
- Consistent JSON error responses.
- OpenAPI documentation with Swagger UI.
- GitHub Actions pipeline for build and tests.

## Tech Stack

- Java 17
- Spring Boot 3
- Spring Web MVC
- Spring Data JPA
- H2 Database
- Caffeine Cache
- springdoc-openapi
- JUnit 5 and AssertJ

## API

| Method | Path | Description |
| --- | --- | --- |
| `GET` | `/api/v1/pokemon/{identifier}` | Get one Pokemon by name or ID. |
| `GET` | `/api/v1/pokemon?query=pika&limit=10` | Search Pokemon by name. |
| `GET` | `/api/v1/favorites` | List favorites. |
| `PUT` | `/api/v1/favorites/{pokemonId}` | Add a Pokemon to favorites. |
| `DELETE` | `/api/v1/favorites/{pokemonId}` | Remove a Pokemon from favorites. |

Swagger UI is available at:

```text
http://localhost:8080/swagger-ui.html
```

## Run Locally

```bash
mvn spring-boot:run
```

The API starts at:

```text
http://localhost:8080
```

Or run it with Docker:

```bash
docker build -t pokeapi-clean-api .
docker run --rm -p 8080:8080 pokeapi-clean-api
```

## Example Requests

```bash
curl http://localhost:8080/api/v1/pokemon/pikachu
curl "http://localhost:8080/api/v1/pokemon?query=char&limit=5"
curl -X PUT http://localhost:8080/api/v1/favorites/25
curl http://localhost:8080/api/v1/favorites
```

## Tests

```bash
mvn test
```

## Architecture

```text
dev.portfolio.pokeapi
+-- config              # Application properties and HTTP client configuration
+-- external.pokeapi    # PokeAPI integration models and client
+-- favorites           # Persistence model and repository
+-- pokemon             # API DTOs, controller, mapper and use cases
+-- shared.error        # API error handling
```

## Why This Project Exists

The original version was useful for learning Spring Boot. This rebuild keeps the Pokemon domain, but focuses on maintainability and code quality so the repository can be pinned on a GitHub profile.

## Suggested Repository Setup

Create a new GitHub repository from this folder, keep the commit history clean, and pin it on your profile. The old class project can stay as learning history, while this repo represents your current backend standards.
