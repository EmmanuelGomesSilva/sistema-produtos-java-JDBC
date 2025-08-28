package com.emmanuel.cadastro.produto.service;

import com.emmanuel.cadastro.produto.model.Produto;
import com.emmanuel.cadastro.produto.repository.ProdutoRepository;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.*;

public class ProdutoService {
    private final Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
    private final ProdutoRepository repository = new ProdutoRepository();


    public void cadastrarProduto() {
        System.out.println("Nome do produto: ");
        String nome = scanner.nextLine();

        System.out.println("Valor do produto:");
        double preco = scanner.nextDouble();
        scanner.nextLine();

        Produto produto = new Produto(0, nome, preco);
        repository.cadastrarProduto(produto);

    }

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

    public void removerProduto() {
        System.out.println("Digite o ID do produto: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        repository.removerProduto(id);

    }

}


