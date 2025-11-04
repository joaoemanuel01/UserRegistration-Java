

## User Registration System

Este projeto é um sistema simples de cadastro de usuários desenvolvido em **Java**, utilizando **JDBC** para conexão com o PostgreSQL. O objetivo é demonstrar um CRUD básico (Create, Read, Update e Delete) com boas práticas de organização de código e separação de responsabilidades.



## Estrutura do Projeto

O projeto segue uma arquitetura organizada em camadas:

**app/:** contém a classe Main, responsável pela interação com o usuário via console.

**dao/:** contém a classe UserDAO, responsável pelo acesso e manipulação dos dados no banco.

**db/:** contém a classe DatabaseConnection, responsável pela conexão com o banco de dados PostgreSQL.

**entitie/:** contém a classe User, que representa a entidade de usuário no sistema.



## Funcionalidades

Cadastro de usuário com:
  - CPF

  - Nome

  - E-mail

  - Senha (armazenada com hash via BCrypt)

  - Data de nascimento

  - Exclusão de usuário pelo CPF

  - Persistência de dados no PostgreSQL


## Tecnologias Utilizadas:

- Java 17+

- PostgreSQL

- JDBC

- BCrypt para hashing seguro de senhas

- IntelliJ IDEA como ambiente de desenvolvimento

## Configuração do Banco de Dados

Crie o banco de dados no PostgreSQL:
```sql
CREATE DATABASE userregistration;
```

Crie a tabela Usuarios:
```sql
CREATE TABLE usuarios (
    cpf VARCHAR(14) PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    senha VARCHAR(255) NOT NULL,
    dt_nascimento DATE NOT NULL
);
```

Atualize as credenciais de conexão no arquivo DatabaseConnection.java:
```Java
private static final String URL = "jdbc:postgresql://localhost:5432/userregistration";
private static final String USER = "postgres";
private static final String PASSWORD = "sua_senha";
```

## Como Executar:
1. Clone o repositório:
   ```bash
   git clone https://github.com/seuusuario/UserRegistration-Java.git
   ```
2. Abra o projeto no IntelliJ IDEA.
3. Execute a classe Main para iniciar o menu interativo no console.
4. Escolha as opções desejadas:
   - 1 Para Cadastrar
   - 2 Para Excluir um Usuário
   - 0 Para Parar a Execução do programa


## Exemplo de Execução no Console
```
=========== MENU ============
1 - Cadastrar
2 - Excluir
0 - Sair
Escolha uma opcao: 1

Digite seu cpf:
123.456.789-00
Digite seu nome:
João Emanuel
Digite seu e-mail:
ribeirojoaoemanuel@gmail.com
Digite sua Data de Nascimento (ANO-MÊS-DIA):
2006-12-26
Digite sua senha:
minhasenha123
✅ Usuário cadastrado com sucesso!

=========== MENU ============
1 - Cadastrar
2 - Excluir
0 - Sair
Escolha uma opcao: 2

Digite o CPF do usuário que deseja excluir:
123.456.789-00
✅ Usuário removido com sucesso!

=========== MENU ============
1 - Cadastrar
2 - Excluir
0 - Sair
Escolha uma opcao: 0
Encerrando o programa...
```

## Autor
**João Emanuel Ribeiro Silva Martins**

Estudante de Análise e Desenvolvimento de Sistemas - IPOG 

Contato: ribeirojoaoemanuel@gmail.com
