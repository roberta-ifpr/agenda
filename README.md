# Projeto Agenda de Contatos (Java + JDBC + MVC)

Este projeto tem como objetivo demonstrar o uso do **JDBC** com **MySQL** em uma aplicação Java estruturada no padrão **MVC (Model–View–Controller)**.  
O projeto utiliza **Maven** para gerenciar as dependências e segue uma arquitetura simples, mas completa, com conexão ao banco de dados, DAO e camada de controle.

---

## Estrutura do Projeto

```
agenda/
 ├── src/
 │   └── main/java/br/edu/ifpr/agenda/
 │        ├── model/
 │        │    ├── Contato.java
 │        │    └── dao/
 │        │         ├── ConnectionFactory.java
 │        │         └── ContatoDAO.java
 │        ├── controller/
 │        │    └── ContatoController.java
 │        └── view/
 │             └── Main.java
 └── pom.xml
```

---

## Criação do Banco de Dados MySQL

Antes de executar o projeto, é **necessário criar a base de dados** e as tabelas no MySQL.  
Execute os comandos abaixo no **MySQL Workbench** ou em outro cliente SQL:

```sql
CREATE DATABASE agenda;
USE agenda;

CREATE TABLE contatos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(100),
    celular VARCHAR(20),
    email VARCHAR(80)
);

```

---

## Configuração da Conexão (ConnectionFactory.java)

No arquivo:

```
src/main/java/br/edu/ifpr/agenda/model/dao/ConnectionFactory.java
```

Atualize as informações de conexão com o **nome da base de dados**, **usuário** e **senha** do seu MySQL:

```java
String url = "jdbc:mysql://localhost:3306/agenda?useSSL=false&serverTimezone=America/Sao_Paulo";
String user = "aluno";      // seu usuário do MySQL
String password = "aluno";  // sua senha do MySQL
```

Se a sua senha for diferente, altere o valor de `password`.

---

## Dependência no pom.xml

Certifique-se de adicionar o conector JDBC do MySQL no seu arquivo `pom.xml`:

```xml
<dependencies>
    <dependency>
        <groupId>mysql</groupId>
        <artifactId>mysql-connector-java</artifactId>
        <version>8.0.33</version>
    </dependency>
</dependencies>
```

Após salvar, o **Maven** fará o download automático do driver.

---

## Como Executar

1. Verifique se o MySQL está em execução.
2. Crie o banco e as tabelas conforme o script acima.
3. Atualize as credenciais em `ConnectionFactory.java`.
4. Compile e execute a classe principal:
   ```
   src/main/java/br/edu/ifpr/agenda/view/MainView.java
   ```
5. O console exibirá mensagens de conexão e confirmação da inserção dos dados.

---

## Conceitos Envolvidos

- **MVC**: separação de responsabilidades (Model, View, Controller).
- **DAO (Data Access Object)**: abstração da camada de persistência.
- **Singleton**: garante uma única conexão com o banco.
- **JDBC**: comunicação direta com o banco de dados relacional.

---

**Dica:**  
Se você estiver usando o **VSCode**, pode abrir o terminal integrado e rodar o programa diretamente com:
```bash
mvn compile exec:java -Dexec.mainClass="br.edu.ifpr.agenda.view.MainView"
```
---

**Prof:** Roberta Vanessa Rojo Parcianello  
IFPR Cascavel | Disciplina: LPII
