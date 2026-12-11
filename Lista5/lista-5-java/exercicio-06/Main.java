/*
 * Exercício 06 — Reservas de passagens
 *
 * Use uma LinkedList para reservar passagens, cancelar reservas e exibir a
 * lista. Crie uma classe Reserva com nome, local, CPF da pessoa que
 * reservou, data de entrada e data de saída.
 */
import java.util.LinkedList;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class Main {
    private final List<Reserva> reservas = new LinkedList<>();

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            new Main().executar(scanner);
        } catch (NoSuchElementException fimDaEntrada) {
            System.out.println("Entrada encerrada.");
        }
    }

    private void executar(Scanner scanner) {
        while (true) {
            System.out.println("\n1 - Reservar passagem");
            System.out.println("2 - Cancelar reserva");
            System.out.println("3 - Exibir reservas");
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
        String nome = lerTexto(scanner, "Nome da pessoa que reservou:");
        String local = lerTexto(scanner, "Local de destino:");
        String cpf = lerTexto(scanner, "CPF:");
        String dataDeEntrada = lerTexto(scanner, "Data de entrada (dd/mm/aaaa):");
        String dataDeSaida = lerTexto(scanner, "Data de saída (dd/mm/aaaa):");
        reservas.add(new Reserva(nome, local, cpf, dataDeEntrada, dataDeSaida));
        System.out.println("Reserva criada.");
    }

    private void remover(Scanner scanner) {
        exibir();
        if (reservas.isEmpty()) {
            return;
        }

        System.out.println("Digite o número da opção na lista:");
        try {
            int numero = Integer.parseInt(scanner.nextLine().trim());
            if (numero < 1 || numero > reservas.size()) {
                System.out.println("Número fora da lista.");
                return;
            }

            reservas.remove(numero - 1);
            System.out.println("Reserva cancelada.");
        } catch (NumberFormatException erro) {
            System.out.println("Digite um número inteiro.");
        }
    }

    private void exibir() {
        if (reservas.isEmpty()) {
            System.out.println("Nenhuma reserva cadastrada.");
            return;
        }

        int numero = 1;
        for (Reserva item : reservas) {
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
