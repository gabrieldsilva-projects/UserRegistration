# 📚 Área de Anotações

> Resumo didático do funcionamento da classe `UserDAO.java`.

## 🧩 Estrutura da classe

| Elemento | O que significa |
| --- | --- |
| `package com.userregistration.dao;` | Define que a classe pertence ao pacote `com.userregistration.dao`. |
| `import com.userregistration.config.DatabaseConnection;` | Importa a classe responsável por fornecer a conexão com o banco de dados. |
| `import java.sql.Connection;` | Importa o tipo usado para representar uma conexão ativa. |
| `import java.sql.PreparedStatement;` | Importa a classe usada para executar comandos SQL preparados. |
| `import java.sql.SQLException;` | Importa a exceção relacionada a erros de banco de dados. |
| `public class UserDAO` | Declara a classe de acesso aos dados dos usuários. |
| `private DatabaseConnection conexao;` | Guarda o objeto usado para configurar e obter a conexão. |
| `public UserDAO(DatabaseConnection conexao)` | Construtor que recebe a configuração da conexão. |
| `this.conexao = conexao;` | Associa o objeto recebido ao atributo da própria classe. |

## 📝 Método `cadastrar(...)`

### Parâmetros

- `nome` — nome do usuário.
- `departamento` — departamento ao qual o usuário pertence.
- `email` — endereço de e-mail do usuário.
- `senha` — senha que será armazenada no banco.

O método retorna um valor do tipo `boolean`:

- `true` — indica que o cadastro foi concluído.
- `false` — indica que o cadastro não foi concluído.

### Comando SQL

```java
String sql = "INSERT INTO user (nome, departamento, email, senha) VALUES (?, ?, ?, ?)";
```

Os sinais `?` são parâmetros temporários. Cada um deve receber um dos valores informados pelo método antes da execução do comando.

## 🔌 Conexão e tratamento de erros

```java
try (Connection conexaoBanco = conexao.getConnection()) {
    // Operações com o banco
}
catch (SQLException erro) {
    System.out.println(erro.getMessage());
    return false;
}
```

- `try (...)` abre uma conexão com o banco.
- Os recursos declarados dentro dos parênteses são fechados automaticamente ao final do bloco.
- `catch (SQLException erro)` captura falhas relacionadas à conexão ou às operações SQL.
- `erro.getMessage()` mostra no console a descrição do problema.
- `return false` sinaliza que o cadastro falhou.

## 🔍 Método `buscarPorEmail(...)`

O método recebe um endereço de e-mail e procura o usuário correspondente no banco de dados.

### Comando SQL

```java
String sql = "SELECT idUser, name, departament, email FROM User WHERE email = ?";
```

O valor informado é associado ao parâmetro `?` com:

```java
comando.setString(1, email);
```

### Resultado da consulta

- `executeQuery()` executa a consulta `SELECT` e retorna um `ResultSet`.
- `resultado.next()` verifica se existe um usuário encontrado.
- `resultado.getInt()` obtém o identificador do usuário.
- `resultado.getString()` obtém o nome, o departamento e o e-mail.
- Os dados encontrados são usados para criar um objeto `User`.
- Retorna o objeto `User` quando encontra o registro.
- Retorna `null` quando o e-mail não existe ou ocorre um erro SQL.

## ✅ Estado atual da implementação

> Os métodos `cadastrar(...)` e `buscarPorEmail(...)` já estão implementados.

### Cadastro

- [x] Cria o `PreparedStatement` com `conexaoBanco.prepareStatement(sql)`.
- [x] Associa os parâmetros aos sinais `?` com `setString()`.
- [x] Executa o `INSERT` com `executeUpdate()`.
- [x] Retorna `true` quando pelo menos uma linha é inserida.
- [x] Retorna `false` caso ocorra um erro SQL.

### Busca por e-mail

- [x] Cria o `PreparedStatement` da consulta.
- [x] Associa o e-mail ao parâmetro `?`.
- [x] Executa a consulta com `executeQuery()`.
- [x] Converte o resultado encontrado em um objeto `User`.
- [x] Retorna `null` quando não encontra o usuário ou ocorre uma falha SQL.
