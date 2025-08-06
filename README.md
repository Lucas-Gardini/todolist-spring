# 📝 Todo List - Spring Boot

Uma aplicação de gerenciamento de tarefas desenvolvida em **Java** com **Spring Boot** durante o curso introdutório de Java da **Rocketseat**.

## 🚀 Sobre o Projeto

Esta é uma API REST para gerenciamento de listas de tarefas (Todo List) que permite aos usuários criar contas, fazer login e gerenciar suas tarefas pessoais de forma segura e eficiente.

### 🎯 Objetivo

O projeto foi desenvolvido como parte do curso [Java com Spring Boot - Curso Introdutório](https://app.rocketseat.com.br/journey/java-com-spring-boot-curso-introdutorio) da Rocketseat, com o objetivo de aprender os fundamentos do desenvolvimento backend com Java e Spring Boot.

## ✨ Funcionalidades

### 👤 Gestão de Usuários

-   ✅ Cadastro de novos usuários
-   ✅ Validação de usuários únicos
-   ✅ Criptografia de senhas com BCrypt
-   ✅ Sistema de autenticação

### 📋 Gestão de Tarefas

-   ✅ Criação de tarefas
-   ✅ Listagem de tarefas por usuário
-   ✅ Edição de tarefas existentes
-   ✅ Definição de prioridades (ALTA, MEDIA, BAIXA)
-   ✅ Controle de datas de início e fim
-   ✅ Sistema de autorização (usuários só podem ver suas próprias tarefas)

### 🔧 Recursos Técnicos

-   ✅ API REST completa
-   ✅ Banco de dados H2 (em memória)
-   ✅ Console H2 para visualização dos dados
-   ✅ Validações de entrada
-   ✅ Tratamento de erros
-   ✅ Containerização com Docker

## 🛠️ Tecnologias Utilizadas

### Backend

-   **Java 17** - Linguagem de programação
-   **Spring Boot 3.5.4** - Framework principal
-   **Spring Data JPA** - Persistência de dados
-   **Spring Web** - Desenvolvimento de APIs REST
-   **H2 Database** - Banco de dados em memória

### Segurança

-   **BCrypt** - Criptografia de senhas (at.favre.lib)

### Ferramentas

-   **Maven** - Gerenciamento de dependências
-   **Lombok** - Redução de código boilerplate
-   **Docker** - Containerização

## 📁 Estrutura do Projeto

```
src/
├── main/
│   ├── java/
│   │   └── com/lucasgardini/todolist/
│   │       ├── TodolistApplication.java
│   │       ├── usuarios/
│   │       │   ├── UsuarioModel.java
│   │       │   ├── IUsuarioRepository.java
│   │       │   └── UsuariosController.java
│   │       ├── tarefas/
│   │       │   ├── TarefaModel.java
│   │       │   ├── ITarefaRepository.java
│   │       │   ├── TarefasController.java
│   │       │   └── enums/
│   │       │       └── TarefaPrioridade.java
│   │       ├── filtros/
│   │       │   └── FiltroTarefaAuth.java
│   │       └── utils/
│   │           └── Utils.java
│   └── resources/
│       └── application.properties
```

## 🔌 Endpoints da API

### Usuários

| Método | Endpoint     | Descrição              |
| ------ | ------------ | ---------------------- |
| `POST` | `/usuarios/` | Cadastrar novo usuário |

### Tarefas

| Método | Endpoint        | Descrição                  |
| ------ | --------------- | -------------------------- |
| `POST` | `/tarefas/`     | Criar nova tarefa          |
| `GET`  | `/tarefas/`     | Listar tarefas do usuário  |
| `PUT`  | `/tarefas/{id}` | Atualizar tarefa existente |

## 📋 Exemplos de Uso

### Cadastrar Usuário

```bash
POST /usuarios/
Content-Type: application/json

{
  "nome": "João Silva",
  "usuario": "joao.silva",
  "senha": "123456"
}
```

### Criar Tarefa

```bash
POST /tarefas/
Content-Type: application/json
Authorization: Basic <usuario:senha>

{
  "descricao": "Estudar Spring Boot",
  "titulo": "Curso Rocketseat",
  "prioridade": "ALTA",
  "dataInicio": "2025-08-06T09:00:00",
  "dataFim": "2025-08-06T18:00:00"
}
```

## 🚀 Como Executar

### Pré-requisitos

-   **Java 17** ou superior
-   **Maven 3.6+** ou use o wrapper incluído
-   **Docker** (opcional)

### Executando Localmente

1. **Clone o repositório**

```bash
git clone <url-do-repositorio>
cd todolist-spring
```

2. **Execute com Maven**

```bash
./mvnw spring-boot:run
```

3. **Acesse a aplicação**

-   API: http://localhost:8080
-   Console H2: http://localhost:8080/h2-console

### Executando com Docker

1. **Construa a imagem**

```bash
docker build -t todolist-spring .
```

2. **Execute o container**

```bash
docker run -p 8080:8080 todolist-spring
```

## 🗄️ Configuração do Banco de Dados

A aplicação utiliza o **H2 Database** em memória por padrão. As configurações estão em `application.properties`:

```properties
spring.datasource.url=jdbc:h2:mem:todolistdb
spring.datasource.driver-class-name=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.h2.console.enabled=true
```

### Acessando o Console H2

-   URL: http://localhost:8080/h2-console
-   JDBC URL: `jdbc:h2:mem:todolistdb`
-   User: `sa`
-   Password: (deixe vazio)

## 🔒 Segurança

-   **Autenticação Basic Auth** para endpoints de tarefas
-   **Criptografia BCrypt** para senhas de usuários
-   **Autorização por usuário** (cada usuário vê apenas suas tarefas)
-   **Validação de dados** de entrada

## 🎓 Aprendizados

Durante o desenvolvimento desta aplicação foram aplicados conceitos como:

-   **Arquitetura MVC** com Spring Boot
-   **Injeção de Dependências**
-   **JPA/Hibernate** para persistência
-   **Validações** e tratamento de erros
-   **Segurança** em APIs REST
-   **Testes** automatizados
-   **Containerização** com Docker

## 📚 Recursos Adicionais

-   [Documentação Spring Boot](https://spring.io/projects/spring-boot)
-   [Curso Java Rocketseat](https://app.rocketseat.com.br/journey/java-com-spring-boot-curso-introdutorio)
-   [Documentação H2 Database](https://h2database.com/)

## 📄 Licença

Este projeto foi desenvolvido para fins educacionais como parte do curso da Rocketseat.

---

**Desenvolvido com ❤️ por [Lucas Gardini](https://github.com/lucasgardini) durante o curso Java da Rocketseat** 🚀
