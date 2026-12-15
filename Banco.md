# Tabela de Banco de Dados

## Usuários 

| Campo | Tipo | Observação |
| :---: | :---: | :---| 
| IdUser | ``Int, Primary Key, Auto_Increment``  | Identificador único de cada usuário |
| nome | ``Varchar(255)`` | Nome completo do usuário | 
| setor | ``Varchar(100)`` | Departamento ou setor do usuário | 
| email | ``Varchar(100) Unique`` | E-mail único utilizado para identificação | 
| senha | ``Varchar(100)`` | Senha armazenada do usuário
| data_create | ``TIMESTAMP DEFAULT CURRENT_TIMESTAMP`` | data de criação do usuário | 

> Todos os campos serão not null