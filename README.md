# UserRegistration

Sistema de cadastro e gerenciamento de usuários desenvolvido como projeto de estudo com HTML, CSS, Java e MySQL.

> **Versão atual:** `1.0.0`  
> **Status:** 🟡 Em Desenvolvimento

## 📋 Sobre o projeto

O projeto reúne uma interface web inicial e uma camada Java preparada para conexão com o banco de dados MySQL.

### Implementado até o momento

- Tela de login/cadastro na página inicial.
- Tela de usuário.
- Interface do painel administrativo.
- Formulário visual para cadastro de usuários.
- Tabela visual para consulta de usuários.
- Classe Java para conexão com o banco de dados.
- Definição da tabela `Usuários` no banco de dados.

### Recursos em desenvolvimento

- Integração entre as páginas HTML e o back-end Java.
- Validação e autenticação de credenciais.
- Cadastro, consulta, edição e exclusão de usuários.
- Criação automática do banco e das tabelas.

## 🚀 Tecnologias utilizadas

- HTML5
- CSS3
- Java
- Maven
- MySQL
- JDBC com MySQL Connector/J

## 🗂️ Estrutura do projeto

```text
UserRegistration/
├── index.html
├── README.md
├── Banco.md
├── LICENSE
├── assets/
│   ├── img/
│   └── styles/
│       └── style.css
├── src/
│   └── pages/
│       ├── admin.html
│       └── user.html
└── backend/
    ├── pom.xml
    ├── src/
    │   └── main/
    │       └── java/
    │           └── com/
    │               └── userregistration/
    │                   ├── Main.java
    │                   └── model/
    │                   │     └── User.java
    │                   └── dao/
    │                   │     └── UserDAO.java
    │                   └── config/
    │                       └── DatabaseConnection.java
    └── target/
        ├── classes/
        └── user-registration-1.0.0.jar
```

> Os diretórios `target/` são gerados pelo Maven e não precisam ser versionados.

## ⚙️ Pré-requisitos

- JDK 25 ou superior
- Maven
- MySQL
- Navegador web

## 🔧 Configuração do banco de dados

Crie no MySQL um banco chamado `user_registration`:

```sql
CREATE DATABASE user_registration;
USE user_registration;
```

Depois, crie a tabela conforme definida em [Banco.md](Banco.md):

```sql
CREATE TABLE Usuarios (
    IdUser INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(255) NOT NULL,
    departamet VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL UNIQUE,
    senha VARCHAR(100) NOT NULL,
    data_create TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

Os dados de conexão padrão estão configurados em [DatabaseConnection.java](backend/src/main/java/com/userregistration/config/DatabaseConnection.java):

| Configuração | Valor padrão |
|---|---|
| Host | `localhost` |
| Porta | `3306` |
| Banco | `user_registration` |
| Usuário | `root` |
| Senha | vazia |

Altere o construtor padrão caso o ambiente MySQL utilize outra configuração.

## ▶️ Como executar

### Front-end

Abra o arquivo [index.html](index.html) diretamente no navegador ou utilize uma extensão de servidor local no VS Code.

- Página inicial: `index.html`
- Painel administrativo: `src/pages/admin.html`
- Tela de usuário: `src/pages/user.html`

### Back-end

Na raiz do diretório `backend`, compile o projeto:

```bash
mvn compile
```

Execute a classe principal:

```bash
mvn exec:java -Dexec.mainClass="com.userregistration.Main"
```

Ao executar corretamente, a aplicação deverá estabelecer uma conexão com o MySQL e exibir `Conexão com o MySQL estabelecida!`.

## 🗃️ Dependências

A dependência principal declarada no [pom.xml](backend/pom.xml) é:

- `com.mysql:mysql-connector-j:9.7.0`

## 📝 Licença

Este projeto está licenciado sob a licença [MIT](LICENSE).

## 👤 Autor

Desenvolvido por **Gabriel Da Silva**.

