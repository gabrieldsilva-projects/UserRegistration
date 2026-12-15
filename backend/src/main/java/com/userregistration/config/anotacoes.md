# 📚 Área para anotações

| Campo | Explicação |
| :--: |  :--: |
| **``getConnection``** | tenta estabelecer a conexão com o mysql |
| **``Throws SQLException``** | informa que uma falha poderá ser propagada para quem a chamou |

## Conexão com mysql 

```java
1    public Connection getConnection() throws SQLException { 
2        String url = "jdbc:mysql://" + host + ":" + port + "/" + database;
3 
4         return DriverManager.getConnection(url, user, password);5
5 
6    }
```

**Linha 2**:
>> String url = "jdbc:mysql://" + host + ":" + port + "/" + database;

Monta a URL JDBC com o endereço, a porta e o nome do banco.

**Linha 4:**
> return DriverManager.getConnection(url, user, password);5

Solicita a conexão ao DriverManager e retorna o objeto Connection ao método 
que chamou getConnection().
