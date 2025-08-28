package com.emmanuel.cadastro.produto.model;

/**
 * Classe que representa um produto no sistema.
 * Contém informações básicas como id, nome e preço.
 */
public class Produto {
    private int id;
    private String nome;
    private double preco;

    /**
     * Construtor completo do produto.
     *
     * @param id    Identificador único do produto.
     * @param nome  Nome do produto.
     * @param preco Preço do produto.
     */
    public Produto(int id, String nome, double preco) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
    }

    public Produto() {
    }

    /**
     * Retorna o ID do produto.
     * @return inteiro representando o ID.
     */
    public int getId() {
        return id;
    }

    /**
     * Define o ID do produto.
     * @param id Identificador único do produto.
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Retorna o nome do produto.
     * @return nome do produto.
     */
    public String getNome() {
        return nome;
    }

    /**
     * Define o nome do produto.
     * @param nome Nome do produto.
     */
    public void setNome(String nome) {
        this.nome = nome;
    }

    /**
     * Retorna o preço do produto.
     * @return preço do produto.
     */
    public double getPreco() {
        return preco;
    }

    /**
     * Define o preço do produto.
     * @param preco Preço do produto.
     */
    public void setPreco(double preco) {
        this.preco = preco;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Nome: " + nome + " | Preço: R$ " + preco;
    }

}
