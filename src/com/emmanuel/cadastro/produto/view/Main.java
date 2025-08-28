package com.emmanuel.cadastro.produto.view;

import com.emmanuel.cadastro.produto.service.ProdutoService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ProdutoService service = new ProdutoService();

        int opcao = -1;
        while (opcao != 0) {
            System.out.println("=== MENU ===");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar produtos");
            System.out.println("3 - Remover produto");
            System.out.println("4 - Atualizar produto");
            System.out.println("0 - Sair");
            System.out.println("Escolha uma opção: ");
                opcao = scanner.nextInt();
                scanner.nextLine();

            switch (opcao) {
                    case 1 -> service.cadastrarProduto();
                    case 2 -> service.listarProdutos();
                    case 3 -> service.removerProduto();
                    case 4 -> service.atualizarProduto();
                    case 0 -> System.out.println("saindo...");
                    default -> System.out.println("Opção inválida");
                }

        }
        scanner.close();







    }

}
