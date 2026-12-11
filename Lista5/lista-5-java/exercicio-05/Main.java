/*
 * Exercício 05 — Fila de impressão
 *
 * Use uma LinkedList para adicionar documentos à fila e simular a
 * impressão. Crie uma classe Impressao com nome e número de páginas.
 */
import java.util.LinkedList;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    private final LinkedList<Impressao> fila = new LinkedList<>();

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            new Main().executar(scanner);
        } catch (NoSuchElementException fimDaEntrada) {
            System.out.println("Entrada encerrada.");
        }
    }

    private void executar(Scanner scanner) {
        while (true) {
            System.out.println("\n1 - Adicionar documento");
            System.out.println("2 - Imprimir próximo documento");
            System.out.println("0 - Sair");
            System.out.println("Escolha uma opção:");

            switch (scanner.nextLine().trim()) {
                case "1":
                    adicionar(scanner);
                    break;
                case "2":
                    imprimirProximo();
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Opção inválida.");
            }
        }
    }

    private void adicionar(Scanner scanner) {
        System.out.println("Nome do documento:");
        String nome = scanner.nextLine().trim();
        if (nome.isEmpty()) {
            System.out.println("Informe um nome para o documento.");
            return;
        }

        System.out.println("Número de páginas:");
        try {
            int paginas = Integer.parseInt(scanner.nextLine().trim());
            if (paginas <= 0) {
                System.out.println("O número de páginas deve ser maior que zero.");
                return;
            }

            fila.addLast(new Impressao(nome, paginas));
            System.out.println("Documento adicionado à fila.");
        } catch (NumberFormatException erro) {
            System.out.println("Digite um número inteiro.");
        }
    }

    private void imprimirProximo() {
        if (fila.isEmpty()) {
            System.out.println("A fila de impressão está vazia.");
            return;
        }

        Impressao documento = fila.removeFirst();
        System.out.println("Imprimindo: " + documento);
    }
}
