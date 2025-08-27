package com.emmanuel.cadastro.produto.service;

import com.emmanuel.cadastro.produto.model.Produto;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.*;

public class ProdutoService {
    private final Scanner scanner = new Scanner(System.in).useLocale(Locale.US);
    private final List<Produto> produtos = new ArrayList<>();


    public void cadastrarProduto() {
        System.out.println("ID do produto: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        for (Produto p : produtos) {
            if (p.getId() == id) {
                System.out.println("ID já cadastrado. Tente outro!");
                return;
            }
        }

        System.out.println("Nome do produto: ");
        String nome = scanner.nextLine();

        System.out.println("Valor do produto:");
        double valor = scanner.nextDouble();
        scanner.nextLine();

        Produto produto = new Produto(id, nome, valor);
        produtos.add(produto);
        System.out.println("Produto cadastrado com sucesso!");

    }

    public void listarProdutos() {
        if (produtos.isEmpty()) {
            System.out.println("Nenhum produto cadastrado!");
        } else {
            for (Produto p : produtos) {
                System.out.println(p);

            }
        }
    }

    public void removerProduto() {
        System.out.println("Digite o ID do produto: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        boolean removido = produtos.removeIf(p -> p.getId() == id);

        if (!removido) {
            System.out.println("Produto não encontrado!");
        } else {
            System.out.println("Produto removido com secessso!");
        }

    }

    public void atualizarProduto() {
        System.out.println("Digite o ID do produto: ");
        int id = scanner.nextInt();
        scanner.nextLine();

        Optional<Produto> produtoOptional = produtos.stream()
                .filter(p -> p.getId() == id)
                .findFirst();

        if (produtoOptional.isPresent()) {
            Produto p = produtoOptional.get();

            System.out.println("Digite o novo nome do produto: ");
            p.setNome(scanner.nextLine());

            System.out.println("Digite o novo valor do produto: ");
            p.setPreco(scanner.nextDouble());
            scanner.nextLine(); // limpar buffer

            System.out.println("O produto foi atualizado.");
        } else {
            System.out.println("Produto não cadastrado!");
        }


    }

    public void salvarEmArquivo() {
        try {
            FileWriter fileWriter = new FileWriter("produtos.txt");
            for (Produto p : produtos) {
                String linha = p.getId() + "; " + p.getNome() + "; " + p.getPreco();
                fileWriter.write(linha + "\n");
            }
            fileWriter.close();
            System.out.println("Arquivo salvo com sucesso!");
        } catch (Exception e) {
            System.out.println("Erro ao salvar o arquivo.");

        }
    }
    public void carregarDeArquivo(){
        produtos.clear();
        try(BufferedReader bufferedReader = new BufferedReader(new FileReader("produtos.txt"))){
                String linha;
                while ((linha = bufferedReader.readLine()) != null){
                    String campos [] = linha.split(";");
                    int id = Integer.parseInt(campos[0].trim());
                    String nome = campos[1].trim();
                    double preco = Double.parseDouble(campos[2].trim());

                    Produto produto = new Produto(id, nome, preco);
                    produtos.add(produto);
                }
                bufferedReader.close();
        } catch (Exception e) {
            System.out.println("Erro ao carregar o arquivo!");
        }
    }
}
