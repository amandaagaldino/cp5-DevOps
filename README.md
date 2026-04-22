# Task Manager API - Sistema de Gerenciamento de Tarefas Empresariais

[![Build Status](https://dev.azure.com/yourorg/task-manager/_apis/build/status/task-manager-api)](https://dev.azure.com/yourorg/task-manager/_build/latest?definitionId=1)
[![License](https://img.shields.io/badge/license-MIT-blue.svg)](LICENSE)

API REST completa para gerenciamento de tarefas empresariais com pipeline CI/CD automatizado, containerização Docker e deploy em Azure.

## 📋 Índice

- [Sobre o Projeto](#sobre-o-projeto)
- [Tecnologias Utilizadas](#tecnologias-utilizadas)
- [Arquitetura](#arquitetura)
- [Funcionalidades](#funcionalidades)
- [Pré-requisitos](#pré-requisitos)
- [Instalação e Execução](#instalação-e-execução)
- [Testes](#testes)
- [Docker](#docker)
- [CI/CD Pipeline](#cicd-pipeline)
- [Endpoints da API](#endpoints-da-api)
- [Estrutura do Projeto](#estrutura-do-projeto)

## 🎯 Sobre o Projeto

Sistema de gerenciamento de tarefas empresariais desenvolvido com foco em DevOps, implementando práticas modernas de desenvolvimento, containerização e entrega contínua.

### Características Principais

- ✅ API REST completa com CRUD
- ✅ Integração com Oracle Database
- ✅ Containerização com Docker
- ✅ Orquestração com Docker Compose
- ✅ Pipeline CI/CD automatizado no Azure DevOps
- ✅ Testes automatizados
- ✅ Deploy automatizado em Staging e Production
- ✅ Health checks e monitoramento

## 🚀 Tecnologias Utilizadas

### Backend
- **Java 17** - Linguagem de programação
- **Spring Boot 3.2.0** - Framework principal
- **Spring Web** - API REST
- **Spring Data JPA** - Persistência de dados
- **Maven** - Gerenciamento de dependências

### Banco de Dados
- **Oracle Database XE 21c** - Banco de dados relacional
- **Oracle JDBC Driver** - Conectividade
- **Hibernate** - ORM

### DevOps
- **Docker** - Containerização
- **Docker Compose** - Orquestração local
- **Azure DevOps** - CI/CD Pipeline
- **Azure Container Registry** - Registro de imagens
- **Azure Web App for Containers** - Hospedagem

### Testes
- **JUnit 5** - Framework de testes
- **Mockito** - Mocking
- **Spring Boot Test** - Testes de integração

## 🏗️ Arquitetura

O projeto segue uma arquitetura em camadas (Layered Architecture):

```
┌─────────────────────────────────────┐
│         Controller Layer            │  ← REST Endpoints
├─────────────────────────────────────┤
│          Service Layer              │  ← Business Logic
├─────────────────────────────────────┤
│        Repository Layer             │  ← Data Access
├─────────────────────────────────────┤
│         Entity Layer                │  ← Domain Models
└─────────────────────────────────────┘
           ↓
    Oracle Database
```

### Camadas

- **Controller**: Endpoints REST, validação de entrada
- **Service**: Lógica de negócio, transações
- **Repository**: Acesso a dados, queries
- **Entity**: Modelos de domínio, mapeamento JPA
- **DTO**: Objetos de transferência de dados
- **Exception**: Tratamento global de erros

## ⚡ Funcionalidades

### Entidade Task

```java
- id: Long
- titulo: String
- descricao: String
- status: TaskStatus (PENDENTE, EM_ANDAMENTO, CONCLUIDA)
- prioridade: TaskPrioridade (BAIXA, MEDIA, ALTA)
- dataCriacao: LocalDateTime
- dataAtualizacao: LocalDateTime
```

### Operações CRUD

- ✅ Criar nova tarefa
- ✅ Listar todas as tarefas
- ✅ Buscar tarefa por ID
- ✅ Atualizar tarefa
- ✅ Deletar tarefa
- ✅ Filtrar por status
- ✅ Filtrar por prioridade

## 📦 Pré-requisitos

### Para Execução Local (sem Docker)

- Java 17 ou superior
- Maven 3.6+
- Oracle Database XE 21c

### Para Execução com Docker

- Docker 20.10+
- Docker Compose 2.0+

### Para CI/CD

- Conta Azure DevOps
- Azure Subscription
- Azure Container Registry
- Azure Web App for Containers

## 🔧 Instalação e Execução

### 1. Execução Local (sem Docker)

#### Passo 1: Clone o repositório

```bash
git clone https://github.com/seu-usuario/task-manager-api.git
cd task-manager-api
```

#### Passo 2: Configure o banco de dados

Certifique-se de que o Oracle Database está rodando e configure as variáveis de ambiente:

```bash
export DB_HOST=localhost
export DB_PORT=1521
export DB_NAME=XEPDB1
export DB_USER=system
export DB_PASSWORD=oracle
```

#### Passo 3: Compile o projeto

```bash
mvn clean install
```

#### Passo 4: Execute a aplicação

```bash
mvn spring-boot:run
```

A aplicação estará disponível em: `http://localhost:8080`

### 2. Execução com Docker Compose (Recomendado)

#### Passo 1: Clone o repositório

```bash
git clone https://github.com/seu-usuario/task-manager-api.git
cd task-manager-api
```

#### Passo 2: Suba o ambiente completo

```bash
docker compose up -d
```

Este comando irá:
- Baixar a imagem do Oracle Database XE
- Construir a imagem da aplicação
- Criar a rede personalizada
- Criar o volume persistente
- Iniciar os containers

#### Passo 3: Acompanhe os logs

```bash
docker compose logs -f task-manager-api
```

#### Passo 4: Verifique o status

```bash
docker compose ps
```

A aplicação estará disponível em: `http://localhost:8080`

O banco de dados estará disponível em: `localhost:1521`

#### Parar o ambiente

```bash
docker compose down
```

#### Parar e remover volumes

```bash
docker compose down -v
```

## 🧪 Testes

### Executar todos os testes

```bash
mvn test
```

### Executar testes com relatório de cobertura

```bash
mvn clean test jacoco:report
```

O relatório estará disponível em: `target/site/jacoco/index.html`

### Testes Implementados

- ✅ TaskServiceTest - Testes unitários do serviço
  - Criação de tarefas
  - Listagem de tarefas
  - Busca por ID
  - Atualização de tarefas
  - Deleção de tarefas
  - Filtros por status e prioridade
  - Tratamento de exceções

## 🐳 Docker

### Dockerfile

O projeto utiliza **multi-stage build** para otimizar o tamanho da imagem:

- **Stage 1 (Build)**: Compila o código usando Maven
- **Stage 2 (Runtime)**: Executa a aplicação com JRE Alpine

### Construir imagem manualmente

```bash
docker build -t task-manager-api:latest .
```

### Executar container manualmente

```bash
docker run -d \
  -p 8080:8080 \
  -e DB_HOST=host.docker.internal \
  -e DB_PORT=1521 \
  -e DB_NAME=XEPDB1 \
  -e DB_USER=system \
  -e DB_PASSWORD=oracle \
  --name task-manager-api \
  task-manager-api:latest
```

### Docker Compose

O `docker-compose.yml` configura:

- **Serviço oracle-db**:
  - Imagem: gvenzl/oracle-xe:21-slim
  - Porta: 1521
  - Volume persistente: oracle-data
  - Health check configurado

- **Serviço task-manager-api**:
  - Build a partir do Dockerfile
  - Porta: 8080
  - Dependência do banco de dados
  - Variáveis de ambiente configuradas
  - Health check via actuator

- **Rede**: taskmanager-network (bridge)
- **Volume**: oracle-data (persistente)

## 🔄 CI/CD Pipeline

### Visão Geral do Pipeline

O pipeline Azure DevOps está configurado com 4 stages:

```
┌──────────┐    ┌─────────────┐    ┌──────────────┐    ┌────────────────┐
│   Test   │ -> │ Build Image │ -> │Deploy Staging│ -> │Deploy Production│
└──────────┘    └─────────────┘    └──────────────┘    └────────────────┘
```

### Stage 1: Test

**Objetivo**: Compilar código e executar testes automatizados

**Etapas**:
1. Cache de dependências Maven
2. Compilação do código (`mvn clean compile`)
3. Execução de testes unitários (`mvn test`)
4. Publicação de resultados de testes
5. Geração de relatório de cobertura
6. Build do JAR (`mvn package`)
7. Publicação de artefatos

**Critério de Sucesso**: Todos os testes devem passar

### Stage 2: Build Image

**Objetivo**: Construir e publicar imagem Docker

**Etapas**:
1. Build da imagem Docker
2. Tag da imagem com BuildId e latest
3. Push para Azure Container Registry

**Critério de Sucesso**: Imagem publicada com sucesso no ACR

### Stage 3: Deploy Staging

**Objetivo**: Deploy automático no ambiente de staging

**Etapas**:
1. Deploy no Azure Web App for Containers (Staging)
2. Configuração de variáveis de ambiente
3. Verificação de health check
4. Validação do deployment

**Critério de Sucesso**: Health check retorna 200 OK

**URL**: `https://task-manager-api-staging.azurewebsites.net`

### Stage 4: Deploy Production

**Objetivo**: Deploy automático no ambiente de produção

**Etapas**:
1. Deploy no Azure Web App for Containers (Production)
2. Configuração de variáveis de ambiente
3. Verificação de health check
4. Validação do deployment
5. Notificação de conclusão

**Critério de Sucesso**: Health check retorna 200 OK

**URL**: `https://task-manager-api-production.azurewebsites.net`

### Configuração do Pipeline

#### Variáveis Necessárias

Configure as seguintes variáveis no Azure DevOps:

**Service Connections**:
- `AzureContainerRegistry` - Conexão com ACR
- `AzureServiceConnection` - Conexão com Azure Subscription

**Variáveis de Staging**:
- `STAGING_DB_HOST`
- `STAGING_DB_PORT`
- `STAGING_DB_NAME`
- `STAGING_DB_USER`
- `STAGING_DB_PASSWORD`

**Variáveis de Production**:
- `PROD_DB_HOST`
- `PROD_DB_PORT`
- `PROD_DB_NAME`
- `PROD_DB_USER`
- `PROD_DB_PASSWORD`

#### Trigger

O pipeline é acionado automaticamente em:
- Push para branch `main`
- Push para branch `develop`

### Ambientes

Configure os ambientes no Azure DevOps:

1. **staging** - Ambiente de homologação
2. **production** - Ambiente de produção (com aprovação manual opcional)

## 📡 Endpoints da API

### Base URL

- Local: `http://localhost:8080`
- Staging: `https://task-manager-api-staging.azurewebsites.net`
- Production: `https://task-manager-api-production.azurewebsites.net`

### Endpoints

#### 1. Criar Tarefa

```http
POST /tasks
Content-Type: application/json

{
  "titulo": "Implementar nova funcionalidade",
  "descricao": "Desenvolver módulo de relatórios",
  "status": "PENDENTE",
  "prioridade": "ALTA"
}
```

**Resposta**: 201 Created

```json
{
  "id": 1,
  "titulo": "Implementar nova funcionalidade",
  "descricao": "Desenvolver módulo de relatórios",
  "status": "PENDENTE",
  "prioridade": "ALTA",
  "dataCriacao": "2024-01-15T10:30:00",
  "dataAtualizacao": "2024-01-15T10:30:00"
}
```

#### 2. Listar Todas as Tarefas

```http
GET /tasks
```

**Resposta**: 200 OK

```json
[
  {
    "id": 1,
    "titulo": "Implementar nova funcionalidade",
    "descricao": "Desenvolver módulo de relatórios",
    "status": "PENDENTE",
    "prioridade": "ALTA",
    "dataCriacao": "2024-01-15T10:30:00",
    "dataAtualizacao": "2024-01-15T10:30:00"
  }
]
```

#### 3. Buscar Tarefa por ID

```http
GET /tasks/{id}
```

**Resposta**: 200 OK ou 404 Not Found

#### 4. Atualizar Tarefa

```http
PUT /tasks/{id}
Content-Type: application/json

{
  "titulo": "Implementar nova funcionalidade - Atualizado",
  "descricao": "Desenvolver módulo de relatórios com gráficos",
  "status": "EM_ANDAMENTO",
  "prioridade": "ALTA"
}
```

**Resposta**: 200 OK

#### 5. Deletar Tarefa

```http
DELETE /tasks/{id}
```

**Resposta**: 204 No Content

#### 6. Filtrar por Status

```http
GET /tasks/status/{status}
```

Valores válidos: `PENDENTE`, `EM_ANDAMENTO`, `CONCLUIDA`

**Resposta**: 200 OK

#### 7. Filtrar por Prioridade

```http
GET /tasks/prioridade/{prioridade}
```

Valores válidos: `BAIXA`, `MEDIA`, `ALTA`

**Resposta**: 200 OK

### Health Check

```http
GET /actuator/health
```

**Resposta**: 200 OK

```json
{
  "status": "UP",
  "components": {
    "db": {
      "status": "UP"
    }
  }
}
```

## 📁 Estrutura do Projeto

```
task-manager-api/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/
│   │   │       └── taskmanager/
│   │   │           ├── TaskManagerApplication.java
│   │   │           ├── controller/
│   │   │           │   └── TaskController.java
│   │   │           ├── service/
│   │   │           │   └── TaskService.java
│   │   │           ├── repository/
│   │   │           │   └── TaskRepository.java
│   │   │           ├── entity/
│   │   │           │   ├── Task.java
│   │   │           │   ├── TaskStatus.java
│   │   │           │   └── TaskPrioridade.java
│   │   │           ├── dto/
│   │   │           │   ├── TaskRequest.java
│   │   │           │   └── TaskResponse.java
│   │   │           └── exception/
│   │   │               ├── TaskNotFoundException.java
│   │   │               ├── ErrorResponse.java
│   │   │               └── GlobalExceptionHandler.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/
│           └── com/
│               └── taskmanager/
│                   └── service/
│                       └── TaskServiceTest.java
├── Dockerfile
├── .dockerignore
├── docker-compose.yml
├── azure-pipelines.yml
├── pom.xml
└── README.md
```

### Descrição dos Componentes

- **TaskManagerApplication.java**: Classe principal Spring Boot
- **TaskController.java**: REST Controller com endpoints
- **TaskService.java**: Lógica de negócio e transações
- **TaskRepository.java**: Interface JPA para acesso a dados
- **Task.java**: Entidade JPA mapeada para tabela TASKS
- **TaskStatus.java**: Enum com status das tarefas
- **TaskPrioridade.java**: Enum com prioridades
- **TaskRequest.java**: DTO para requisições (com validações)
- **TaskResponse.java**: DTO para respostas
- **TaskNotFoundException.java**: Exceção customizada
- **ErrorResponse.java**: DTO para respostas de erro
- **GlobalExceptionHandler.java**: Tratamento global de exceções
- **TaskServiceTest.java**: Testes unitários do serviço

## 🎓 Conceitos DevOps Implementados

### 1. Integração Contínua (CI)

- ✅ Build automatizado a cada commit
- ✅ Testes automatizados no pipeline
- ✅ Validação de qualidade de código
- ✅ Geração de artefatos

### 2. Entrega Contínua (CD)

- ✅ Deploy automatizado em Staging
- ✅ Deploy automatizado em Production
- ✅ Versionamento de imagens Docker
- ✅ Rollback facilitado

### 3. Containerização

- ✅ Dockerfile otimizado com multi-stage
- ✅ Imagens leves e seguras
- ✅ Isolamento de ambientes
- ✅ Portabilidade

### 4. Orquestração

- ✅ Docker Compose para ambiente local
- ✅ Gerenciamento de dependências entre serviços
- ✅ Volumes persistentes
- ✅ Redes isoladas

### 5. Infraestrutura como Código

- ✅ Pipeline definido em YAML
- ✅ Configuração versionada
- ✅ Reprodutibilidade
- ✅ Documentação como código

### 6. Monitoramento

- ✅ Health checks configurados
- ✅ Actuator endpoints
- ✅ Logs estruturados
- ✅ Métricas de aplicação

## 🤝 Contribuindo

1. Fork o projeto
2. Crie uma branch para sua feature (`git checkout -b feature/AmazingFeature`)
3. Commit suas mudanças (`git commit -m 'Add some AmazingFeature'`)
4. Push para a branch (`git push origin feature/AmazingFeature`)
5. Abra um Pull Request

## 📝 Licença

Este projeto está sob a licença MIT. Veja o arquivo [LICENSE](LICENSE) para mais detalhes.
