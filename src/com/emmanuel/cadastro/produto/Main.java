package com.emmanuel.cadastro.produto;

import com.emmanuel.cadastro.produto.repository.ProdutoRepository;
import com.emmanuel.cadastro.produto.service.ProdutoService;

import java.util.Locale;
import java.util.Scanner;

/**
 * Classe principal responsável por inicializar o sistema de cadastro de produtos.
 * Apresenta o menu interativo e direciona as opções escolhidas para o {@link ProdutoService}.
 */
public class Main {

    /**
     * Método principal que executa o sistema de produtos.
     *
     * @param args argumentos de linha de comando (não utilizados neste projeto).
     */
    public static void main(String[] args) {
        ProdutoRepository repository = new ProdutoRepository();
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
        ProdutoService service = new ProdutoService(scanner, repository);

        int opcao;

        do {
            System.out.println("\n=== Sistema de Produtos ===");
            System.out.println("1 - Cadastrar produto");
            System.out.println("2 - Listar produtos");
            System.out.println("3 - Atualizar produto");
            System.out.println("4 - Remover produto");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine(); // consome quebra de linha

            switch (opcao) {
                case 1 -> service.cadastrarProduto();
                case 2 -> service.listarProdutos();
                case 3 -> service.atualizarProduto();
                case 4 -> service.removerProduto();
                case 0 -> System.out.println("Saindo do sistema...");
                default -> System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);

        scanner.close();
    }
}
