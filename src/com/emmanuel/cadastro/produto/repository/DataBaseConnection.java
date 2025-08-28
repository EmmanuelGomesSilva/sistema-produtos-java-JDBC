package com.emmanuel.cadastro.produto.repository;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Classe utilitária responsável por gerenciar a conexão com o banco de dados MySQL.
 * Centraliza as informações de URL, usuário e senha, fornecendo um método estático
 * para obter a conexão.
 */
public class DataBaseConnection {
    private static  final String URL = "jdbc:mysql://localhost:3306/sistema_produtos";
    private static final String USER = "root";
    private static final  String PASSWORD = "#Deicide051008";

    /**
     * Retorna uma conexão ativa com o banco de dados.
     *
     * @return objeto {@link Connection} conectado ao banco.
     * @throws SQLException caso ocorra algum erro na conexão.
     */
    public static Connection getConnection() throws SQLException{
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
