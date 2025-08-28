package com.emmanuel.cadastro.produto.service;

import com.emmanuel.cadastro.produto.model.Produto;
import com.emmanuel.cadastro.produto.repository.ProdutoRepository;

import java.util.*;

/**
 * Classe responsável por centralizar a lógica de negócio relacionada a {@link Produto}.
 * Faz a ponte entre a camada de entrada (usuário) e a camada de persistência (repository).
 */
public class ProdutoService {
    private final Scanner scanner;
    private final ProdutoRepository repository;

    /**
     * Construtor para inicializar o service com repositório e scanner.
     *
     * @param repository repositório responsável pela persistência de produtos.
     * @param scanner    entrada de dados utilizada para capturar informações do usuário.
     */
    public ProdutoService(Scanner scanner, ProdutoRepository repository) {
        this.scanner = scanner;
        this.repository = repository;
    }

    /**
     * Solicita ao usuário os dados de um novo produto e o cadastra no banco.
     */
    public void cadastrarProduto() {
        System.out.println("Nome do produto: ");
        String nome = scanner.nextLine();

        System.out.println("Valor do produto:");
        double preco = scanner.nextDouble();
        scanner.nextLine(); // quebra de linha

        Produto produto = new Produto(0, nome, preco);
        repository.cadastrarProduto(produto);

    }

    /**
     * Lista todos os produtos existentes no banco de dados.
     */
    public void listarProdutos() {
        List<Produto> produtos = repository.listarProdutos();
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado!");
        } else {
            for (Produto p : produtos) {
                System.out.println(p);

            }
        }
    }
    /**
     * Solicita ao usuário o ID de um produto e atualiza seus dados.
     */
    public void atualizarProduto() {
        System.out.println("Digite o ID do produto: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        System.out.println("Digite o novo nome do produto: ");
        String nome = scanner.nextLine();

        System.out.println("Digite o novo valor do produto: ");
        double preco = scanner.nextDouble();
        scanner.nextLine(); // limpar buffer

        Produto produto = new Produto(id, nome, preco);
        repository.atualizarProduto(produto);
    }

    /**
     * Solicita ao usuário o ID de um produto e o remove do banco de dados.
     */
    public void removerProduto() {
        System.out.println("Digite o ID do produto: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        repository.removerProduto(id);

    }

}


