/*
 * Exercício 04 — Lista de compras
 *
 * Use um ArrayList para adicionar, remover e exibir itens da lista de
 * compras. Crie uma classe Compra com nome e data de validade.
 */
package exercicio04;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    private final List<Compra> compras = new ArrayList<>();

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            new Main().executar(scanner);
        } catch (NoSuchElementException fimDaEntrada) {
            System.out.println("Entrada encerrada.");
        }
    }

    private void executar(Scanner scanner) {
        while (true) {
            System.out.println("\n1 - Adicionar item");
            System.out.println("2 - Remover item");
            System.out.println("3 - Exibir compras");
            System.out.println("0 - Sair");
            System.out.println("Escolha uma opção:");

            switch (scanner.nextLine().trim()) {
                case "1":
                    adicionar(scanner);
                    break;
                case "2":
                    remover(scanner);
                    break;
                case "3":
                    exibir();
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }

    private void adicionar(Scanner scanner) {
        String nome = lerTexto(scanner, "Nome do item:");
        String dataDeValidade = lerTexto(scanner, "Data de validade (dd/mm/aaaa):");
        compras.add(new Compra(nome, dataDeValidade));
        System.out.println("Item adicionado.");
    }

    private void remover(Scanner scanner) {
        exibir();
        if (compras.isEmpty()) {
            return;
        }

        System.out.println("Digite o número da opção na lista:");
        try {
            int numero = Integer.parseInt(scanner.nextLine().trim());
            if (numero < 1 || numero > compras.size()) {
                System.out.println("Número fora da lista.");
                return;
            }

            compras.remove(numero - 1);
            System.out.println("Item removido.");
        } catch (NumberFormatException erro) {
            System.out.println("Digite um número inteiro.");
        }
    }

    private void exibir() {
        if (compras.isEmpty()) {
            System.out.println("A lista de compras está vazia.");
            return;
        }

        int numero = 1;
        for (Compra item : compras) {
            System.out.println(numero + " - " + item);
            numero++;
        }
    }

    private String lerTexto(Scanner scanner, String mensagem) {
        while (true) {
            System.out.println(mensagem);
            String texto = scanner.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("Preencha este campo.");
        }
    }
}
