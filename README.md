# Loja PC & Suporte

API REST para gestão de uma loja de PCs com assistência técnica: cadastro de clientes, equipamentos e serviços, e controle de ordens de serviço (OS). Projeto desenvolvido com foco em **arquitetura em camadas**, **regras de negócio bem modeladas** e, numa fase posterior, **automação de fluxos com agentes de IA**.

[![CI](https://github.com/DocCaio/Store-Pc/actions/workflows/ci.yml/badge.svg)](https://github.com/DocCaio/Store-Pc/actions/workflows/ci.yml)
![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.2.0-6DB33F)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-18-336791)

---

## Sumário

- [Visão geral](#visão-geral)
- [Status do projeto](#status-do-projeto)
- [Tecnologias](#tecnologias)
- [Arquitetura](#arquitetura)
- [Pré-requisitos](#pré-requisitos)
- [Como executar](#como-executar)
- [Variáveis de ambiente](#variáveis-de-ambiente)
- [Testes](#testes)
- [Integração contínua](#integração-contínua)
- [Documentação da API](#documentação-da-api)
- [Roadmap](#roadmap)
- [Decisões de arquitetura](#decisões-de-arquitetura)

---

## Visão geral

O sistema cobre o fluxo básico de uma assistência técnica:

1. O **cliente** é cadastrado.
2. Seus **equipamentos** (notebook, desktop, etc.) são registrados.
3. Os **serviços** oferecidos pela loja ficam em catálogo.
4. Uma **ordem de serviço** liga cliente, equipamento e serviços, e acompanha o atendimento até a conclusão.

## Status do projeto

| Módulo                                   | Situação            |
| ---------------------------------------- | ------------------- |
| Domínio, DTOs, repositories e services   | Concluído           |
| Tratamento global de erros (`ProblemDetail`) | Concluído       |
| Controllers (Cliente, Equipamento, Servico) | Em desenvolvimento |
| Migrations (Flyway)                      | Em desenvolvimento  |
| Ordem de Serviço                         | Planejado (fase 2)  |
| Agente de triagem com IA                 | Planejado (fase 3)  |

## Tecnologias

- **Java 21**
- **Spring Boot 4.2.0** (Web MVC, Data JPA, Validation, Actuator)
- **PostgreSQL** com **Flyway** para versionamento do schema
- **Maven** (com Maven Wrapper)
- **Docker Compose** para o banco local
- **GitHub Actions** para CI
- **springdoc-openapi** para documentação interativa (Swagger UI)

## Arquitetura

Monolito organizado em camadas, com separação clara de responsabilidades:

```
src/main/java/com/example/loja_pc_suporte/
├── controller/    # Camada HTTP: recebe requisições e devolve respostas
├── service/       # Regras de negócio
├── repository/    # Acesso a dados (Spring Data JPA)
├── domain/        # Entidades e enums do domínio
├── dto/           # Records de request/response (contrato da API)
└── exception/     # Exceções de negócio e handler global (ProblemDetail)
```

Princípios adotados:

- Controllers finos: sem regra de negócio.
- Entidades nunca são expostas diretamente; a API usa DTOs.
- Erros padronizados no formato `ProblemDetail` (RFC 9457).
- O schema do banco é gerenciado apenas pelo Flyway (`ddl-auto: validate`).
- Nenhum segredo versionado: credenciais vêm de variáveis de ambiente.

## Pré-requisitos

- JDK 21
- Docker e Docker Compose
- Git

## Como executar

```bash
# 1. Clone o repositório
git clone https://github.com/SEU_USUARIO/loja-pc-suporte.git
cd loja-pc-suporte

# 2. Crie o arquivo de variáveis de ambiente e preencha os valores
cp .env.example .env

# 3. Suba o PostgreSQL local
docker compose up -d

# 4. Execute a aplicação
./mvnw spring-boot:run
```

A API ficará disponível em `http://localhost:8080`.

## Variáveis de ambiente

Definidas no arquivo `.env` (nunca versionado). Use o `.env.example` como modelo.

| Variável                 | Descrição                          | Padrão      |
| ------------------------ | ---------------------------------- | ----------- |
| `SPRING_PROFILES_ACTIVE` | Perfil ativo (`dev` ou `prod`)     | `dev`       |
| `SERVER_PORT`            | Porta da aplicação                 | `8080`      |
| `DB_HOST`                | Host do PostgreSQL                 | `localhost` |
| `DB_PORT`                | Porta do PostgreSQL                | `5432`      |
| `DB_NAME`                | Nome do banco                      | `lojapc`    |
| `DB_USERNAME`            | Usuário do banco                   | obrigatória |
| `DB_PASSWORD`            | Senha do banco                     | obrigatória |

> A aplicação não sobe se `DB_USERNAME` ou `DB_PASSWORD` não estiverem definidas. Isso é intencional.

## Testes

```bash
./mvnw clean verify
```

Os testes de integração precisam de um PostgreSQL acessível com as variáveis de ambiente acima.

## Integração contínua

O workflow em `.github/workflows/ci.yml` roda a cada push e pull request na branch `main`:

- Sobe um PostgreSQL descartável como service container.
- Compila e executa todos os testes com Java 21.
- Publica os relatórios do Surefire como artefato.

Configuração necessária no GitHub: criar o secret `CI_DB_PASSWORD` em *Settings > Secrets and variables > Actions*.

## Documentação da API

Com a aplicação rodando em perfil `dev`, a documentação interativa fica em:

- Swagger UI: `http://localhost:8080/swagger-ui.html`
- OpenAPI (JSON): `http://localhost:8080/v3/api-docs`

Em produção a documentação é desabilitada.

Health check: `GET /actuator/health`

## Roadmap

- [x] Camadas de domínio, repository e service
- [x] Tratamento global de exceções
- [ ] Controllers REST com validação
- [ ] Migrations Flyway
- [ ] Testes de service e de controller
- [ ] **Fase 2:** Ordem de Serviço com ciclo de vida (`ABERTA` → `EM_ANALISE` → `EM_REPARO` → `CONCLUIDA` / `CANCELADA`)
- [ ] **Fase 3:** agente de triagem com IA que abre OS a partir da descrição do problema, usando a própria API como ferramenta, com confirmação humana antes de gravar dados
- [ ] Frontend (React/Next.js) para atendentes e clientes

## Decisões de arquitetura

As decisões relevantes são registradas como ADRs em [`docs/adr/`](docs/adr/).

---

Desenvolvido por **Caio** como projeto de estudo em arquitetura, regras de negócio e automação com agentes.
