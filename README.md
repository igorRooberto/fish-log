<h1 align="center">🎣 Fish Log</h1>

<p align="center">
  <img src="https://img.shields.io/badge/Java-21-orange" alt="Java 21">
  <img src="https://img.shields.io/badge/Spring_Boot-4.1.3-brightgreen" alt="Spring Boot 4.1.3">
  <img src="https://img.shields.io/badge/Maven-Build-blue" alt="Maven">
  <img src="https://img.shields.io/badge/OpenAPI-3.0-green" alt="OpenAPI">
</p>

## About Fish Log

Fish Log é uma API REST desenvolvida com Java 21 e Spring Boot para centralizar e simplificar o registro de atividades de pesca. O projeto foi pensado para tornar o gerenciamento de dados de campo organizado, confiável e fácil de integrar, oferecendo recursos essenciais como:

- Gerenciamento completo de [pescarias](#uso-e-endpoints-da-api) com validação de período e localização.
- Registro detalhado de [capturas](#uso-e-endpoints-da-api) vinculadas a pescarias, espécies e iscas.
- Catálogo padronizado de [espécies de peixes](#uso-e-endpoints-da-api).
- Controle organizado de [iscas](#uso-e-endpoints-da-api).
- Arquitetura em camadas bem definida com Use Cases, DTOs e Mappers.
- Tratamento global de exceções e [documentação OpenAPI](#documentação-openapi).

Fish Log é acessível, testado e oferece uma base sólida para aplicações modernas de registro de pesca.

## Uso e Endpoints da API

A API disponibiliza os seguintes recursos REST sob o prefixo base `/api/v1`:

### Pescarias (`/api/v1/fishing-trips`)

| Método | Endpoint | Descrição |
| :--- | :--- | :--- |
| `POST` | `/api/v1/fishing-trips` | Registra uma nova pescaria |
| `GET` | `/api/v1/fishing-trips` | Lista todas as pescarias |
| `GET` | `/api/v1/fishing-trips/{id}` | Busca uma pescaria pelo ID |
| `PUT` | `/api/v1/fishing-trips/{id}` | Atualiza uma pescaria |
| `DELETE` | `/api/v1/fishing-trips/{id}` | Remove uma pescaria |

### Capturas (`/api/v1/catches`)

| Método | Endpoint | Descrição |
| :--- | :--- | :--- |
| `POST` | `/api/v1/catches` | Registra uma nova captura |
| `GET` | `/api/v1/catches` | Lista todas as capturas |
| `GET` | `/api/v1/catches/{id}` | Busca uma captura pelo ID |
| `PUT` | `/api/v1/catches/{id}` | Atualiza uma captura |
| `DELETE` | `/api/v1/catches/{id}` | Remove uma captura |

### Espécies de Peixes (`/api/v1/fish-species`)

| Método | Endpoint | Descrição |
| :--- | :--- | :--- |
| `POST` | `/api/v1/fish-species` | Cadastra uma nova espécie |
| `GET` | `/api/v1/fish-species` | Lista todas as espécies |
| `GET` | `/api/v1/fish-species/{id}` | Busca uma espécie pelo ID |
| `PUT` | `/api/v1/fish-species/{id}` | Atualiza uma espécie |
| `DELETE` | `/api/v1/fish-species/{id}` | Remove uma espécie |

### Iscas (`/api/v1/baits`)

| Método | Endpoint | Descrição |
| :--- | :--- | :--- |
| `POST` | `/api/v1/baits` | Cadastra uma nova isca |
| `GET` | `/api/v1/baits` | Lista todas as iscas |
| `GET` | `/api/v1/baits/{id}` | Busca uma isca pelo ID |
| `PUT` | `/api/v1/baits/{id}` | Atualiza uma isca |
| `DELETE` | `/api/v1/baits/{id}` | Remove uma isca |

**Exemplo de requisição (`POST /api/v1/fishing-trips`):**
```json
{
  "location": "Lago Corumbá IV",
  "startDateTime": "2026-12-03T06:00:00",
  "endDateTime": "2026-12-03T16:00:00"
}
```
**Response (`201 Created`):**
* **Body:** vazio
* **Header:** `Location: /api/v1/fishing-trips/{id}`
