# Guia de Instalação e Execução - Sistema LMS

## Pré-requisitos

### Software Necessário
- **Java 21** ou superior
- **Node.js 18** ou superior
- **npm** (incluído com Node.js)
- **Git** (para clonar o repositório)
- **Angular 19**

### Verificação dos Pré-requisitos
```bash
# Verificar Java
java -version

# Verificar Node.js
node --version

# Verificar npm
npm --version

# Verificar Git
git --version
```

## Estrutura do Projeto

```
lms-system/
├── lms-backend/          # Aplicação Spring Boot
│   ├── src/
│   ├── pom.xml
│   └── mvnw
├── lms-frontend/         # Aplicação Angular
│   ├── src/
│   ├── package.json
│   └── angular.json
├── schema.sql           # Script de criação do banco
├── lms_er_diagram.mmd   # Diagrama ER
└── documentacao/        # Documentos do projeto
```

## Instalação e Execução

### 1. Backend (Spring Boot)

#### Navegue para o diretório do backend
```bash
cd lms-backend
```

#### Execute a aplicação
```bash
# Linux/Mac
./mvnw spring-boot:run

# Windows
mvnw.cmd spring-boot:run
```

#### Verificação
- A aplicação estará disponível em: `http://localhost:8081`
- Console H2 disponível em: `http://localhost:8081/h2-console`
  - JDBC URL: `jdbc:h2:mem:lmsdb`
  - Username: `sa`
  - Password: (deixar em branco)

### 2. Frontend (Angular)

#### Em um novo terminal, navegue para o diretório do frontend
```bash
cd lms-frontend
```

#### Instale as dependências
```bash
npm install
```

#### Instale as dependências Angular CLI
```bash
npm install -g @angular/cli@19.0.0
```

#### Execute a aplicação
```bash
ng serve npm start
```

#### Verificação
- A aplicação estará disponível em: `http://localhost:4200`

## Credenciais de Acesso

### Usuários Pré-configurados

#### Estudante de Teste
- **Email**: `teste@teste.com`
- **Senha**: `password`

#### Administrador
- **Usuário**: `admin`
- **Senha**: `admin123`

## Funcionalidades Disponíveis

### Para Estudantes
1. **Login**: Acesse com email e senha
2. **Dashboard**: Visualize informações pessoais e resumo
3. **Matrículas**: Matricule-se em até 3 cursos
4. **Tarefas**: Registre atividades de estudo
5. **Histórico**: Visualize tarefas e matrículas

### Para Administradores
1. **Login**: Acesse com usuário e senha de admin
2. **Gestão de Cursos**: Criar, editar e excluir cursos
3. **Relatórios**: Visualizar dados do sistema

## APIs Disponíveis

### Endpoints Principais

#### Autenticação
```
POST /api/auth/login
Content-Type: application/json
{
  "username": "teste@teste.com",
  "password": "password"
}
```

#### Cursos (Público)
```
GET /api/cursos
```

#### Cursos (Admin apenas)
```
POST /api/cursos
Authorization: Basic admin:admin123
Content-Type: application/json
{
  "nome": "Nome do Curso",
  "descricao": "Descrição do curso",
  "dataInicio": "2025-01-01"
}
```

#### Estudantes
```
POST /api/estudantes
Content-Type: application/json
{
  "primeiroNome": "João",
  "ultimoNome": "Silva",
  "email": "joao@email.com",
  "telefone": "11999999999",
  "dataNascimento": "2000-01-01"
}
```

## Solução de Problemas

### Problemas Comuns

#### 1. Porta 8080 já em uso
```bash
# Encontrar processo usando a porta
lsof -i :8080

# Matar o processo
kill -9 <PID>
```

#### 2. Porta 4200 já em uso
```bash
# Executar em porta diferente
ng serve --port 4201
```

#### 3. Erro de CORS
- Verifique se o backend está rodando
- Confirme que as URLs estão corretas nos serviços Angular

#### 4. Banco de dados vazio
- O banco H2 é em memória e é recriado a cada restart
- Os dados iniciais são criados automaticamente pelo DataInitializer

### Logs e Debugging

#### Backend
- Logs aparecem no console onde o Spring Boot está rodando
- Nível de log pode ser ajustado em `application.properties`

#### Frontend
- Use as ferramentas de desenvolvedor do browser (F12)
- Console mostra erros JavaScript e requisições HTTP

## Configurações Avançadas

### Configuração do Banco de Dados

#### Para usar banco persistente (PostgreSQL)
1. Adicione a dependência no `pom.xml`:
```xml
<dependency>
    <groupId>org.postgresql</groupId>
    <artifactId>postgresql</artifactId>
</dependency>
```

2. Atualize `application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/lmsdb
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha
spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
```

### Configuração de CORS

Para permitir outros domínios, edite `SecurityConfig.java`:
```java
configuration.setAllowedOrigins(Arrays.asList("http://seu-dominio.com"));
```

### Configuração de Produção

#### Backend
1. Altere `application.properties` para produção
2. Configure banco de dados externo
3. Ajuste configurações de segurança

#### Frontend
1. Execute build de produção:
```bash
ng build --prod
```
2. Sirva os arquivos estáticos gerados em `dist/`

## Estrutura de Desenvolvimento

### Adicionando Novas Funcionalidades

#### Backend
1. Criar entidade em `entity/`
2. Criar repositório em `repository/`
3. Implementar serviço em `service/`
4. Criar controller em `controller/`
5. Adicionar DTOs se necessário

#### Frontend
1. Criar modelo em `models/`
2. Criar serviço em `services/`
3. Criar componente em `components/`
4. Adicionar rota em `app.routes.ts`

### Dados do Sistema
- Como o banco é em memória, os dados são perdidos ao reiniciar
- Para persistir dados, configure um banco externo
- Exporte dados via H2 Console se necessário

