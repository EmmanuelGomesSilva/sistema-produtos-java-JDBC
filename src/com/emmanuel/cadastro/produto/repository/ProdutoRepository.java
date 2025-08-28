package com.emmanuel.cadastro.produto.repository;

import com.emmanuel.cadastro.produto.model.Produto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProdutoRepository {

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
    public void atualizarProduto(Produto produto){
        String sql = "UPDATE produtos SET nome=?, preco=? WHERE id=?";
        try(Connection conn = DataBaseConnection.getConnection();
            PreparedStatement stmt = conn.prepareStatement(sql)){
            stmt.setString(1, produto.getNome().trim());// novo nome
            stmt.setDouble(2, produto.getPreco());//novo preço
            stmt.setInt(3, produto.getId());//qual produto atualizar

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
