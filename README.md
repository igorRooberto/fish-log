# 🎣 Fish Log API

API REST desenvolvida em **Java 21 com Spring Boot** para registro e gerenciamento completo de pescarias, capturas, espécies de peixes e iscas. O projeto foi construído com foco em boas práticas de arquitetura (Controllers, UseCases, DTOs, Mappers e tratamento global de exceções) e documentação OpenAPI.

---

## 📋 Índice

- [Pré-requisitos](#-pré-requisitos)
- [Instalação e Execução](#-instalação-e-execução)
- [Uso e Endpoints da API](#-uso-e-endpoints-da-api)
- [Documentação OpenAPI](#-documentação-openapi)
- [Como Contribuir](#-como-contribuir)
- [Licença](#-licença)
- [Autor](#-autor)

---

## 🔧 Pré-requisitos

Antes de começar, verifique se você possui as seguintes ferramentas instaladas em sua máquina:

- [Git](https://git-scm.com)
- [JDK 21+](https://oracle.com)
- Maven *(opcional, pois o projeto já inclui o Maven Wrapper `./mvnw`)*
- Banco de dados configurado conforme o arquivo `src/main/resources/application.yaml`

---

## 🚀 Instalação e Execução

1. **Clone o repositório:**
   ```bash
   git clone https://github.com
   ```

2. **Acesse a pasta do projeto:**
   ```bash
   cd fish-log
   ```

3. **Configure o banco de dados:**
   Ajuste as variáveis de ambiente ou credenciais de acesso no arquivo `src/main/resources/application.yaml`.

4. **Execute a aplicação usando o Maven Wrapper:**
   * No Linux/macOS:
     ```bash
     ./mvnw spring-boot:run
     ```
   * No Windows:
     ```cmd
     mvnw.cmd spring-boot:run
     ```

A API estará disponível em `http://localhost:8080`.

---

## 📌 Uso e Endpoints da API

Abaixo estão os principais recursos disponíveis na aplicação:

### 🚤 Pescarias (`/fishing-trips`)

| Método | Endpoint | Descrição |
| :--- | :--- | :--- |
| `POST` | `/fishing-trips` | Registra uma nova pescaria |
| `GET` | `/fishing-trips` | Lista todas as pescarias cadastradas |
| `GET` | `/fishing-trips/{id}` | Busca uma pescaria específica pelo ID |
| `PUT` | `/fishing-trips/{id}` | Atualiza os dados de uma pescaria |
| `DELETE` | `/fishing-trips/{id}` | Remove uma pescaria |

### 🐟 Capturas (`/catches`)

| Método | Endpoint | Descrição |
| :--- | :--- | :--- |
| `POST` | `/catches` | Registra uma nova captura vinculada a uma pescaria, espécie e isca |
| `GET` | `/catches` | Lista todas as capturas |
| `GET` | `/catches/{id}` | Busca uma captura pelo ID |
| `PUT` | `/catches/{id}` | Atualiza uma captura |
| `DELETE` | `/catches/{id}` | Remove uma captura |

### 🐠 Espécies de Peixes (`/fish-species`)

| Método | Endpoint | Descrição |
| :--- | :--- | :--- |
| `POST` | `/fish-species` | Cadastra uma nova espécie de peixe |
| `GET` | `/fish-species` | Lista todas as espécies |
| `GET` | `/fish-species/{id}` | Busca uma espécie pelo ID |
| `PUT` | `/fish-species/{id}` | Atualiza uma espécie |
| `DELETE` | `/fish-species/{id}` | Remove uma espécie |

### 🪝 Iscas (`/baits`)

| Método | Endpoint | Descrição |
| :--- | :--- | :--- |
| `POST` | `/baits` | Cadastra uma nova isca |
| `GET` | `/baits` | Lista todas as iscas |
| `GET` | `/baits/{id}` | Busca uma isca pelo ID |
| `PUT` | `/baits/{id}` | Atualiza uma isca |
| `DELETE` | `/baits/{id}` | Remove uma isca |

> **Exemplo de requisição (`POST /fishing-trips`):**
> ```json
> {
>   "location": "Lago Corumbá IV",
>   "startDateTime": "2026-12-03T06:00:00",
>   "endDateTime": "2026-12-03T16:00:00"
> }
> ```

---

## 📄 Documentação OpenAPI

Este projeto conta com especificações OpenAPI estruturadas em `src/main/resources/static/openapi/openapi.yaml`. Com a aplicação em execução, você pode acessar a interface interativa (Swagger UI) ou os contratos YAML diretamente pela aplicação.

---

## 🤝 Como Contribuir

Contribuições são bem-vindas! Para colaborar com o projeto:

1. Faça um **Fork** do repositório.
2. Crie uma branch para sua feature ou correção seguindo o padrão semântico:
   ```bash
   git checkout -b feat/nome-da-sua-feature
   ```
3. Faça seus commits seguindo o padrão *Conventional Commits*:
   ```bash
   git commit -m "feat: adiciona nova validação"
   ```
4. Envie para o seu repositório remoto (`git push origin feat/nome-da-sua-feature`).
5. Abra um **Pull Request** descrevendo suas alterações.

---

## 📝 Licença

Este projeto está sob a licença **MIT**. Veja o arquivo [LICENSE](LICENSE) para mais detalhes.

---

## 👨‍💻 Autor

Desenvolvido por **Igor Roberto** — [GitHub](https://github.com)
