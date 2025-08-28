# Sistema de Produtos - Java com JDBC

## 📌 Descrição
Projeto de treino em Java, implementando um CRUD de produtos com persistência em banco de dados MySQL utilizando **JDBC**.

## 🚀 Funcionalidades
- Cadastrar produto
- Listar produtos
- Atualizar produto
- Remover produto

## 🛠️ Requisitos
- Java JDK 11 ou superior
- MySQL instalado e configurado
- IDE de preferência (IntelliJ, Eclipse ou VS Code)

## ▶️ Como rodar
1. Clone o repositório:
```bash
git clone https://github.com/EmmanuelGomesSilva/sistema-produtos-java-JDBC.git
```
2. Configure o banco MySQL:
```
CREATE DATABASE sistema_produtos;

USE sistema_produtos;

CREATE TABLE produtos (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL,
    preco DOUBLE NOT NULL
);
```
3. Abra o projeto na IDE.
4. Execute a classe Main.java.

## 📷 Prints do Sistema

#### Cadastro de produto
![Cadastro](images/cadastrobanco.png)

#### Atualização de produto
![Atualização](images/atualizandoproduto.png)

#### Remoção de produto
![Remoção](images/removendoprotudo.png)