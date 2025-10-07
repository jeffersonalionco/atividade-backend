# Instruções de Execução - Microblog Jefferson

## Pré-requisitos

### 1. Java
- Instale o Java 17 ou superior
- Verifique a instalação: `java -version`

### 2. Maven
- Instale o Maven 3.6 ou superior
- Verifique a instalação: `mvn -version`

### 3. PostgreSQL
- Instale o PostgreSQL 12 ou superior
- Crie um banco de dados chamado `microblog_jefferson`
- Configure usuário e senha (padrão: postgres/postgres)

## Configuração do Banco de Dados

### 1. Criar Banco de Dados
```sql
-- Conecte-se ao PostgreSQL como superusuário
-- Execute os seguintes comandos:

CREATE DATABASE backprojeto;
CREATE USER microblog_user WITH PASSWORD 'microblog_pass';
GRANT ALL PRIVILEGES ON DATABASE backprojeto TO microblog_user;
```

### 2. Configurar Credenciais
Edite o arquivo `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/microblog_jefferson
spring.datasource.username=microblog_user
spring.datasource.password=microblog_pass
```

## Executando a Aplicação

### 1. Desenvolvimento (com dados de exemplo)
```bash
# Navegue até o diretório do projeto
cd microblog-jefferson

# Execute com perfil de desenvolvimento
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

### 2. Produção
```bash
# Execute com perfil de produção
mvn spring-boot:run -Dspring-boot.run.profiles=prod
```

### 3. Testes
```bash
# Execute todos os testes
mvn test

# Execute testes com perfil de teste
mvn test -Dspring-boot.run.profiles=test
```

## Verificando a Aplicação

### 1. Aplicação em Execução
- A aplicação estará disponível em: `http://localhost:8080`
- Verifique se está funcionando: `curl http://localhost:8080/api/usuarios`

### 2. Endpoints Principais
- **Usuários**: `http://localhost:8080/api/usuarios`
- **Posts**: `http://localhost:8080/api/posts`
- **Curtidas**: `http://localhost:8080/api/posts/{postId}/curtir/{usuarioId}`

## Exemplos de Uso

### 1. Criar Usuário
```bash
curl -X POST http://localhost:8080/api/usuarios \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "Jefferson Silva",
    "username": "jefferson_unipar"
  }'
```

### 2. Criar Post
```bash
curl -X POST http://localhost:8080/api/posts \
  -H "Content-Type: application/json" \
  -d '{
    "conteudo": "Primeiro post no microblog da Unipar! #universidade #jefferson",
    "autor": {
      "id": 1
    }
  }'
```

### 3. Curtir Post
```bash
curl -X POST http://localhost:8080/api/posts/1/curtir/1
```

### 4. Listar Posts Cronológicos
```bash
curl http://localhost:8080/api/posts/cronologico?page=0&size=10
```

### 5. Listar Posts por Relevância
```bash
curl http://localhost:8080/api/posts/relevancia?page=0&size=10
```

## Solução de Problemas

### 1. Erro de Conexão com Banco
- Verifique se o PostgreSQL está rodando
- Confirme as credenciais no `application.properties`
- Teste a conexão: `psql -h localhost -U microblog_user -d microblog_jefferson`

### 2. Porta em Uso
- Mude a porta no `application.properties`: `server.port=8081`
- Ou mate o processo na porta 8080: `netstat -ano | findstr :8080`

### 3. Erro de Compilação
- Limpe o projeto: `mvn clean`
- Recompile: `mvn compile`
- Execute novamente: `mvn spring-boot:run`

### 4. Dependências
- Atualize dependências: `mvn dependency:resolve`
- Limpe cache do Maven: `mvn dependency:purge-local-repository`

## Logs e Debug

### 1. Logs da Aplicação
- Logs são exibidos no console
- Nível de log configurado em `application.properties`

### 2. SQL Debug
- Para ver SQL executado, use perfil `dev`
- SQL será exibido no console

### 3. Logs de Erro
- Erros são logados no console
- Verifique stack traces para diagnóstico

## Estrutura do Projeto

```
microblog-jefferson/
├── src/
│   ├── main/
│   │   ├── java/com/unipar/microblog/
│   │   │   ├── controller/     # Controllers REST
│   │   │   ├── entity/         # Entidades JPA
│   │   │   ├── repository/     # Repositórios JPA
│   │   │   ├── service/        # Serviços de negócio
│   │   │   └── dto/           # DTOs para transferência
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── application-dev.properties
│   │       ├── application-prod.properties
│   │       └── data.sql
│   └── test/
│       └── java/com/unipar/microblog/
├── pom.xml
└── README.md
```

## Contato

**Desenvolvido por**: Jefferson  
**Instituição**: Universidade Paranaense (Unipar)  
**Projeto**: Microblog com Curtidas
