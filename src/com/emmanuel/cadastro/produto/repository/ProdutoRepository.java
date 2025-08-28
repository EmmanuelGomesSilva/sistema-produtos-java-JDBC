package com.emmanuel.cadastro.produto.repository;

import com.emmanuel.cadastro.produto.model.Produto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe responsável por gerenciar operações de persistência da entidade {@link Produto}
 * no banco de dados MySQL utilizando JDBC.
 */
public class ProdutoRepository {
    /**
     *
     * Cadastra um novo produto no banco de dados.
     * @param produto objeto Produto a ser cadastrado.
     */
    public void  cadastrarProduto(Produto produto){
        String sql = "INSERT INTO produtos (nome, preco) VALUES (?, ?)";
        try(Connection conn = DataBaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, produto.getNome()); // 1º parâmetro = nome
            stmt.setDouble(2, produto.getPreco()); // 2º parâmetro = preço

            stmt.executeUpdate();
            System.out.println("Produto cadastrado com sucesso!");
        }catch (SQLException e){
            e.printStackTrace();
        }
    }
    /**
     * Lista todos os produtos cadastrados no banco de dados.
     * @return lista de produtos encontrados. Caso não haja produtos, retorna uma lista vazia.
     */
    public List<Produto> listarProdutos(){
        List<Produto> produtos = new ArrayList<>();
        String sql = "SELECT * FROM produtos";
        try(Connection conn = DataBaseConnection.getConnection();
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql)){

            while(rs.next()){
                int id = rs.getInt("id");
                String nome = rs.getNString("nome");
                double preco = rs.getDouble("preco");

                produtos.add(new Produto(id, nome, preco));
            }

        }catch (SQLException e){
            e.printStackTrace();
        }
        return produtos;
    }

    /**
     * Atualiza os dados de um produto existente no banco de dados.
     * @param produto objeto Produto contendo o ID do produto a ser atualizado,
     *                além de novos valores para nome e preço.
     */
    public void atualizarProduto(Produto produto){
        String sql = "UPDATE produtos SET nome=?, preco=? WHERE id=?";
        try(Connection conn = DataBaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1, produto.getNome().trim()); // novo nome
            stmt.setDouble(2, produto.getPreco()); //novo preço
            stmt.setInt(3, produto.getId()); //qual produto atualizar

            int linhasAtualizadas = stmt.executeUpdate();

            if (linhasAtualizadas > 0){
                System.out.println("Produto atualizado com sucesso!");
            }else{
                System.out.println("Produto não encontrado!");
            }

        }catch (SQLException e){
            e.printStackTrace();
        }
    }

    /**
     * Remove um produto existente no banco de dados com base no seu ID.
     * @param id identificador único do produto a ser removido.
     */
    public void removerProduto(int id){
        String sql = "DELETE FROM produtos WHERE id=?";
        try(Connection conn = DataBaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){

            stmt.setInt(1 , id);

            int linhasRemovidas = stmt.executeUpdate();

            if (linhasRemovidas > 0){
                System.out.println("Produto removido com sucesso!");
            }else{
                System.out.println("Produto não encontrado!");
            }

        }catch (SQLException e){
            e.printStackTrace();
        }
    }
}
