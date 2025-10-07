# Microblog Jefferson - Unipar

## 📋 Visão Geral

Este é um projeto de microblog desenvolvido em Spring Boot (backend) com interface web (frontend) para a Universidade Paranaense (Unipar). O sistema permite que usuários criem posts, curtam publicações e visualizem estatísticas.

## 🏗️ Arquitetura do Projeto

### Backend (Spring Boot)
- **Framework**: Spring Boot 3.2.0
- **Banco de Dados**: PostgreSQL
- **ORM**: JPA/Hibernate
- **Validação**: Bean Validation
- **API**: REST

### Frontend (HTML/CSS/JavaScript)
- **Interface**: HTML5, CSS3, JavaScript Vanilla
- **Estilo**: CSS moderno com Font Awesome
- **Comunicação**: Fetch API para chamadas REST

## 📁 Estrutura do Projeto

```
microblog-jefferson/
├── 📄 pom.xml                           # Configuração Maven
├── 📄 README.md                         # Documentação do projeto
├── 📄 INSTRUCOES_EXECUCAO.md           # Instruções de execução
├── 📁 src/
│   ├── 📁 main/
│   │   ├── 📁 java/com/unipar/microblog/
│   │   │   ├── 📄 MicroblogJeffersonApplication.java  # Classe principal Spring Boot
│   │   │   ├── 📁 controller/           # Controladores REST
│   │   │   ├── 📁 entity/              # Entidades JPA
│   │   │   ├── 📁 repository/          # Repositórios JPA
│   │   │   ├── 📁 service/             # Serviços de negócio
│   │   │   └── 📁 dto/                 # Data Transfer Objects
│   │   └── 📁 resources/
│   │       ├── 📄 application.properties    # Configurações principais
│   │       ├── 📄 application-dev.properties # Configurações de desenvolvimento
│   │       ├── 📄 application-prod.properties # Configurações de produção
│   │       ├── 📄 application-test.properties # Configurações de teste
│   │       ├── 📄 data.sql             # Dados iniciais
│   │       └── 📁 static/              # Arquivos estáticos (frontend)
│   └── 📁 test/                        # Testes unitários
└── 📁 target/                          # Artefatos compilados
```

## 🔧 Backend - Estrutura Detalhada

### 📄 Arquivos de Configuração

#### `pom.xml`
Arquivo de configuração Maven que define:
- Dependências do projeto (Spring Boot, PostgreSQL, etc.)
- Versões das bibliotecas
- Plugins de build
- Metadados do projeto

#### `application.properties`
Configurações principais da aplicação:
- Conexão com banco PostgreSQL
- Configurações JPA/Hibernate
- Porta do servidor (8080)
- Níveis de log
- Execução de scripts SQL

#### `application-dev.properties`
Configurações específicas para desenvolvimento:
- DDL auto: create-drop (recria tabelas)
- SQL debug habilitado
- CORS liberado para todas as origens

#### `application-prod.properties`
Configurações para produção:
- DDL auto: validate (apenas valida schema)
- SQL debug desabilitado
- CORS restrito
- Logs em nível INFO

#### `application-test.properties`
Configurações para testes:
- Banco H2 em memória
- Configurações específicas para testes

#### `data.sql`
Script SQL com dados iniciais:
- Usuários de exemplo
- Posts de exemplo
- Curtidas de exemplo
- Executado automaticamente na primeira inicialização

### 📁 Estrutura Java

#### `MicroblogJeffersonApplication.java`
Classe principal do Spring Boot:
- Anotação @SpringBootApplication
- Método main() para inicializar a aplicação
- Configuração automática do Spring

### 📁 Controller (Camada de Apresentação)

#### `UsuarioController.java`
Controlador REST para operações com usuários:
- POST /api/usuarios - Criar usuário
- GET /api/usuarios - Listar usuários
- GET /api/usuarios/{id} - Buscar usuário por ID
- GET /api/usuarios/username/{username} - Buscar por username
- PUT /api/usuarios - Atualizar usuário
- GET /api/usuarios/{id}/estatisticas - Estatísticas do usuário

#### `PostController.java`
Controlador REST para operações com posts:
- POST /api/posts - Criar post
- GET /api/posts/cronologico - Listar posts por ordem cronológica
- GET /api/posts/relevancia - Listar posts por relevância (curtidas)
- GET /api/posts/{id} - Buscar post por ID
- GET /api/posts/autor/{autorId} - Posts de um autor
- GET /api/posts/buscar - Buscar posts por conteúdo
- GET /api/posts/mais-curtido - Post mais curtido
- GET /api/posts/populares - Posts populares
- GET /api/posts/{id}/estatisticas - Estatísticas do post

#### `CurtidaController.java`
Controlador REST para operações com curtidas:
- POST /api/curtidas - Criar curtida
- DELETE /api/curtidas/{id} - Remover curtida
- GET /api/curtidas/post/{postId} - Curtidas de um post
- GET /api/curtidas/usuario/{usuarioId} - Curtidas de um usuário
- PUT /api/posts/{postId}/curtir/{usuarioId} - Alternar curtida
- GET /api/curtidas/verificar/{postId}/{usuarioId} - Verificar se curtiu
- GET /api/curtidas/contador/{postId} - Contador de curtidas
- GET /api/curtidas/estatisticas/{usuarioId} - Estatísticas de curtidas

#### `WebController.java`
Controlador para servir arquivos estáticos:
- GET / - Página inicial (index.html)
- Serve arquivos CSS, JS e imagens

### 📁 Entity (Camada de Dados)

#### `Usuario.java`
Entidade JPA que representa um usuário:
- Campos: id, nome, username
- Relacionamentos: OneToMany com Post e Curtida
- Validações: @NotBlank, @Size
- Anotações JPA: @Entity, @Table, @Id, @GeneratedValue

#### `Post.java`
Entidade JPA que representa um post:
- Campos: id, conteudo, autor, createdAt, likesCount
- Relacionamentos: ManyToOne com Usuario, OneToMany com Curtida
- Validações: @NotBlank, @Size
- Métodos: incrementarLikes(), decrementarLikes()
- @PrePersist para definir data de criação

#### `Curtida.java`
Entidade JPA que representa uma curtida:
- Campos: id, post, usuario, createdAt
- Relacionamentos: ManyToOne com Post e Usuario
- @PrePersist para definir data da curtida
- Regra de negócio: um usuário só pode curtir um post uma vez

### 📁 Repository (Camada de Acesso a Dados)

#### `UsuarioRepository.java`
Interface JPA Repository para usuários:
- Herda de JpaRepository<Usuario, Long>
- Métodos automáticos: save(), findById(), findAll(), delete()
- Métodos customizados: findByUsername(), findByNomeContaining()

#### `PostRepository.java`
Interface JPA Repository para posts:
- Herda de JpaRepository<Post, Long>
- Métodos customizados:
  - findByAutorOrderByCreatedAtDesc() - Posts por autor (cronológico)
  - findAllByOrderByLikesCountDescCreatedAtDesc() - Por relevância
  - findByConteudoContainingIgnoreCase() - Busca por conteúdo
  - findTopByOrderByLikesCountDesc() - Post mais curtido
  - findByLikesCountGreaterThanEqual() - Posts populares

#### `CurtidaRepository.java`
Interface JPA Repository para curtidas:
- Herda de JpaRepository<Curtida, Long>
- Métodos customizados:
  - findByPost() - Curtidas de um post
  - findByUsuario() - Curtidas de um usuário
  - findByPostAndUsuario() - Verificar se usuário curtiu post
  - countByPost() - Contar curtidas de um post
  - countByUsuario() - Contar curtidas de um usuário

### 📁 Service (Camada de Negócio)

#### `UsuarioService.java`
Serviço de negócio para usuários:
- criarUsuario() - Valida e cria usuário
- atualizarUsuario() - Atualiza dados do usuário
- listarTodosUsuarios() - Lista todos os usuários
- buscarUsuarioPorId() - Busca por ID
- buscarUsuarioPorUsername() - Busca por username
- buscarUsuariosPorNome() - Busca por nome
- usernameDisponivel() - Verifica disponibilidade
- usuarioExiste() - Verifica existência
- contarPostsDoUsuario() - Conta posts do usuário
- contarCurtidasDoUsuario() - Conta curtidas do usuário

#### `PostService.java`
Serviço de negócio para posts:
- criarPost() - Valida e cria post
- listarPostsCronologicos() - Lista por ordem cronológica
- listarPostsPorRelevancia() - Lista por relevância
- buscarPostPorId() - Busca por ID
- listarPostsPorAutor() - Posts de um autor
- buscarPostsPorConteudo() - Busca por conteúdo
- buscarPostMaisCurtido() - Post mais curtido
- buscarPostsPopulares() - Posts populares
- postExiste() - Verifica existência
- atualizarContadorCurtidas() - Atualiza contador

#### `CurtidaService.java`
Serviço de negócio para curtidas:
- criarCurtida() - Cria nova curtida
- removerCurtida() - Remove curtida
- alternarCurtida() - Alterna entre curtir/descurtir
- verificarCurtida() - Verifica se usuário curtiu
- contarCurtidasPost() - Conta curtidas de um post
- contarCurtidasUsuario() - Conta curtidas de um usuário
- listarCurtidasPost() - Lista curtidas de um post
- listarCurtidasUsuario() - Lista curtidas de um usuário
- obterEstatisticasCurtidas() - Estatísticas de curtidas

### 📁 DTO (Data Transfer Objects)

#### `PostDTO.java`
DTO para posts sem referências circulares:
- Campos: id, conteudo, autor (UsuarioDTO), createdAt, likesCount
- Construtor que recebe Post e converte para DTO
- Usado para serialização JSON sem problemas de referência circular

#### `UsuarioDTO.java`
DTO para usuários sem referências circulares:
- Campos: id, nome, username
- Construtor que recebe Usuario e converte para DTO
- Usado para serialização JSON sem problemas de referência circular

#### `PostPageDTO.java`
DTO para paginação de posts:
- Campos: content (List<PostDTO>), page, size, totalElements, totalPages
- Campos de navegação: first, last, hasNext, hasPrevious
- Construtor que recebe Page<Post> e converte para DTO
- Usado para retornar posts paginados sem problemas de serialização

#### Outros DTOs
- `EstatisticasPostDTO.java` - Estatísticas de posts
- `EstatisticasUsuarioDTO.java` - Estatísticas de usuários
- `ResultadoCurtidaDTO.java` - Resultado de operações de curtida
- `ContadorCurtidasDTO.java` - Contador de curtidas
- `EstatisticasCurtidasDTO.java` - Estatísticas de curtidas
- `VerificacaoCurtidaDTO.java` - Verificação de curtida

## 🎨 Frontend - Estrutura Detalhada

### 📁 Arquivos Estáticos (`src/main/resources/static/`)

#### `index.html`
Página principal da aplicação:
- Estrutura HTML5 semântica
- Header com navegação e logo
- Seções: Home (feed), Usuários, Criar Post
- Modais para criação de usuários
- Loading overlay e toast notifications
- Integração com Font Awesome para ícones

#### `styles.css`
Estilos CSS da aplicação:
- Design moderno e responsivo
- Cores: azul (#007bff), verde (#28a745), vermelho (#dc3545)
- Layout: header fixo, main content, modais
- Componentes: botões, cards, formulários, loading
- Animações: transições suaves, hover effects
- Responsividade: mobile-first design

#### `script.js`
Lógica JavaScript da aplicação:
- Configuração: API_BASE_URL = 'http://localhost:8080/api'
- Estado global: currentUser, currentSort, users, posts
- Funções principais:
  - initializeApp() - Inicialização da aplicação
  - loadUsers() - Carregar usuários da API
  - loadPosts() - Carregar posts da API
  - renderPosts() - Renderizar posts no DOM
  - renderUsers() - Renderizar usuários no DOM
  - handleCreatePost() - Criar novo post
  - handleCreateUser() - Criar novo usuário
  - handleLike() - Gerenciar curtidas
  - showPage() - Navegação entre páginas
  - showToast() - Notificações toast
  - formatDate() - Formatação de datas

## 🔄 Fluxo de Funcionamento

### 1. Inicialização
1. Spring Boot inicia na porta 8080
2. Hibernate cria/atualiza tabelas no PostgreSQL
3. Script `data.sql` insere dados iniciais
4. Frontend carrega via `index.html`

### 2. Carregamento de Dados
1. Frontend faz requisição para `/api/usuarios`
2. `UsuarioController` chama `UsuarioService`
3. `UsuarioService` usa `UsuarioRepository` para buscar dados
4. Dados são convertidos para DTOs e retornados como JSON
5. Frontend renderiza os dados no DOM

### 3. Criação de Post
1. Usuário preenche formulário no frontend
2. JavaScript envia POST para `/api/posts`
3. `PostController` valida dados e chama `PostService`
4. `PostService` cria `Post` e salva via `PostRepository`
5. Post é retornado como JSON e renderizado no frontend

### 4. Sistema de Curtidas
1. Usuário clica no botão de curtir
2. JavaScript envia PUT para `/api/posts/{id}/curtir/{usuarioId}`
3. `CurtidaController` chama `CurtidaService.alternarCurtida()`
4. `CurtidaService` verifica se já existe curtida
5. Se existe, remove; se não existe, cria
6. Contador de curtidas é atualizado
7. Resultado é retornado e frontend atualiza a interface

## 🗄️ Banco de Dados

### Tabelas

#### `usuarios`
- id (BIGSERIAL PRIMARY KEY)
- nome (VARCHAR(100) NOT NULL)
- username (VARCHAR(50) UNIQUE NOT NULL)

#### `posts`
- id (BIGSERIAL PRIMARY KEY)
- conteudo (VARCHAR(280) NOT NULL)
- autor_id (BIGINT NOT NULL, FK para usuarios.id)
- created_at (TIMESTAMP NOT NULL)
- likes_count (BIGINT NOT NULL DEFAULT 0)

#### `curtidas`
- id (BIGSERIAL PRIMARY KEY)
- post_id (BIGINT NOT NULL, FK para posts.id)
- usuario_id (BIGINT NOT NULL, FK para usuarios.id)
- created_at (TIMESTAMP NOT NULL)
- UNIQUE(post_id, usuario_id) - Um usuário só pode curtir um post uma vez

## 🚀 Como Executar

### Pré-requisitos
- Java 17+
- Maven 3.6+
- PostgreSQL 12+

### Configuração do Banco
1. Instalar PostgreSQL
2. Criar banco `backprojeto`
3. Configurar usuário `postgres` com senha `postgres`

### Execução
```bash
# Compilar projeto
mvn clean compile

# Executar aplicação
mvn spring-boot:run

# Acessar aplicação
http://localhost:8080
```

## 🔧 Configurações Importantes

### Hibernate DDL
- **Desenvolvimento**: `create-drop` (recria tabelas)
- **Produção**: `update` (mantém dados)

### CORS
- **Desenvolvimento**: `*` (todas as origens)
- **Produção**: origens específicas

### Logs
- **Desenvolvimento**: `DEBUG` (SQL visível)
- **Produção**: `INFO` (apenas informações importantes)

## 📊 Funcionalidades

### ✅ Implementadas
- ✅ Criação e listagem de usuários
- ✅ Criação e listagem de posts
- ✅ Sistema de curtidas
- ✅ Ordenação por cronologia e relevância
- ✅ Busca de posts por conteúdo
- ✅ Estatísticas de usuários e posts
- ✅ Interface web responsiva
- ✅ Persistência em PostgreSQL
- ✅ Validação de dados
- ✅ Tratamento de erros

### 🔄 Melhorias Futuras
- 🔄 Sistema de autenticação
- 🔄 Upload de imagens
- 🔄 Comentários em posts
- 🔄 Seguir usuários
- 🔄 Notificações em tempo real
- 🔄 API de busca avançada

## 🐛 Solução de Problemas

### Erro 500 - Serialização JSON
**Problema**: Referências circulares entre entidades JPA
**Solução**: Uso de DTOs para serialização

### Erro de Porta em Uso
**Problema**: Porta 8080 já está sendo usada
**Solução**: `taskkill /f /im java.exe` ou mudar porta no `application.properties`

### Dados não persistem
**Problema**: `spring.jpa.hibernate.ddl-auto=create-drop`
**Solução**: Alterar para `update` no `application.properties`

## 📝 Notas Técnicas

### Padrões Utilizados
- **MVC**: Model-View-Controller
- **Repository**: Padrão de acesso a dados
- **DTO**: Data Transfer Objects
- **REST**: API RESTful
- **JPA**: Java Persistence API

### Boas Práticas
- Validação de dados de entrada
- Tratamento de exceções
- Logs estruturados
- Código limpo e documentado
- Separação de responsabilidades
- Testes unitários

---

**Desenvolvido por**: Jefferson Silva  
**Instituição**: Universidade Paranaense (Unipar)  
**Tecnologias**: Spring Boot, PostgreSQL, HTML5, CSS3, JavaScript
