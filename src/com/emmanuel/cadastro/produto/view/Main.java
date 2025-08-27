package com.emmanuel.cadastro.produto.view;

import com.emmanuel.cadastro.produto.service.ProdutoService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ProdutoService service = new ProdutoService();
        service.carregarDeArquivo();

        int opcao = -1;
        while (opcao != 0) {
            System.out.println("=== MENU ===");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar produtos");
            System.out.println("3 - Remover produto");
            System.out.println("4 - Atualizar produto");
            System.out.println("5 - Salvar em arquivo");
            System.out.println("0 - Sair");
            System.out.println("Escolha uma opção: ");
            if (scanner.hasNext()){
                opcao = scanner.nextInt();
                scanner.nextLine();

                switch (opcao) {
                    case 1 -> {
                        service.cadastrarProduto();
                        service.salvarEmArquivo();
                    }
                    case 2 -> service.listarProdutos();
                    case 3 -> {
                        service.removerProduto();
                        service.salvarEmArquivo();
                    }
                    case 4 -> {
                        service.atualizarProduto();
                        service.salvarEmArquivo();
                    }
                    case 5 -> service.salvarEmArquivo();
                    case 0 -> System.out.println("saindo...");
                    default -> System.out.println("Opção inválida");
                }
            }else{
                System.out.println("Digite um número válido!");
                scanner.nextLine();
            }

        }
        scanner.close();







    }

}
