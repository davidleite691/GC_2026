/*
 * Exercício 03 — Lista de tarefas
 *
 * Use um ArrayList para adicionar, remover e exibir tarefas. Crie uma
 * classe Tarefa com título, data e descrição.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    private final List<Tarefa> tarefas = new ArrayList<>();

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            new Main().executar(scanner);
        } catch (NoSuchElementException fimDaEntrada) {
            System.out.println("Entrada encerrada.");
        }
    }

    private void executar(Scanner scanner) {
        while (true) {
            System.out.println("\n1 - Adicionar tarefa");
            System.out.println("2 - Remover tarefa");
            System.out.println("3 - Exibir tarefas");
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
        String titulo = lerTexto(scanner, "Título:");
        String data = lerTexto(scanner, "Data (dd/mm/aaaa):");
        String descricao = lerTexto(scanner, "Descrição:");
        tarefas.add(new Tarefa(titulo, data, descricao));
        System.out.println("Tarefa adicionada.");
    }

    private void remover(Scanner scanner) {
        exibir();
        if (tarefas.isEmpty()) {
            return;
        }

        System.out.println("Digite o número da opção na lista:");
        try {
            int numero = Integer.parseInt(scanner.nextLine().trim());
            if (numero < 1 || numero > tarefas.size()) {
                System.out.println("Número fora da lista.");
                return;
            }

            tarefas.remove(numero - 1);
            System.out.println("Tarefa removida.");
        } catch (NumberFormatException erro) {
            System.out.println("Digite um número inteiro.");
        }
    }

    private void exibir() {
        if (tarefas.isEmpty()) {
            System.out.println("Nenhuma tarefa cadastrada.");
            return;
        }

        int numero = 1;
        for (Tarefa item : tarefas) {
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
