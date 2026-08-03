<p align="right">
  <a href="#english">Read This in English</a> • <a href="#portugues">Leia em Português</a>
</p>

<h1 id="english">🇺🇸 Banking Transaction System (DAO Pattern)</h1>

This is a back-end project developed in pure Java, focused on data persistence in a relational database using the **DAO (Data Access Object)** architectural pattern.

The system simulates the operations of a financial institution, allowing full management (CRUD) of Agencies and Accounts, while ensuring security in money transfers between clients through manual control of ACID transactions.

## 🚀 Technologies and Architecture
* **Language:** Java
* **Database:** MySQL
* **Communication:** Pure JDBC (Java Database Connectivity).
* **Design Patterns:** 
  * **DAO:** Complete isolation of SQL instructions and database logic from the business rules.
  * **Factory:** Use of factory classes to instantiate DAO implementations.

## 🛠️ How to Run
1. Clone this repository.
2. Execute the `database.sql` script in your MySQL environment.
3. In the `db.properties` file, adjust your credentials.
4. Run the `Program.java` or `Program2.java` class.

<br>
<hr>
<br>

<h1 id="portugues">🇧🇷 Sistema de Transações Bancárias (Padrão DAO)</h1>

Este é um projeto back-end desenvolvido em Java puro focado na persistência de dados em um banco de dados relacional utilizando o padrão arquitetural **DAO (Data Access Object)**.

O sistema simula o controle de uma instituição financeira, permitindo o gerenciamento completo (CRUD) de Agências e Contas, além de garantir a segurança na transferência de valores entre clientes através do controle manual de transações ACID.

## 🚀 Tecnologias e Arquitetura
* **Linguagem:** Java
* **Banco de Dados:** MySQL
* **Comunicação:** JDBC (Java Database Connectivity) puro.
* **Padrões de Projeto:** 
  * **DAO:** Isolamento completo das instruções SQL e da lógica de banco de dados das regras de negócio.
  * **Factory:** Utilização de classes de fábrica para instanciar as implementações do DAO.

## 🛠️ Como Executar
1. Clone este repositório.
2. Execute o script `database.sql` no seu MySQL.
3. No arquivo `db.properties`, ajuste as suas credenciais.
4. Execute a classe `Program.java` ou `Program2.java`.
