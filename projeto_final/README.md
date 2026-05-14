# Sistema de Consultas Médicas

Sistema de agendamento de consultas médicas em Java com arquitetura MVC e banco de dados MySQL.

---

## Pré-requisitos

- Java JDK 17+
- MySQL 8+
- MySQL Connector/J — baixe em https://dev.mysql.com/downloads/connector/j/ (escolha **Platform Independent**, copie o `.jar` para a pasta `libs/`)

---

## Como rodar

**1. Crie o banco de dados**

Abra o MySQL e execute:
```bash
mysql -u root -p < database/schema.sql
```

**2. Crie o arquivo `.env`** na raiz do projeto com suas credenciais:
```
DB_URL=jdbc:mysql://localhost:3306/sistema_consultas
DB_USUARIO=root
DB_SENHA=sua_senha_aqui
```

**3. Compile e execute**

Windows:
```bash
javac -cp ".;libs/*" model/*.java controller/*.java view/*.java Main.java
java -cp ".;libs/*" Main
```

Mac/Linux:
```bash
javac -cp ".:libs/*" model/*.java controller/*.java view/*.java Main.java
java -cp ".:libs/*" Main
```

---

## Funcionalidades

- Agendar, listar, confirmar, cancelar e reagendar consultas
- Notificações de consultas pendentes de confirmação
- Dados salvos em banco MySQL

---

## Tecnologias

- Java 17
- MySQL 8
- JDBC
