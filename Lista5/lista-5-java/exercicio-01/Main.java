/*
 * Exercício 01 — Soma e média de um array
 *
 * Leia cinco números inteiros e armazene-os em um array. Calcule e exiba a
 * soma e a média dos valores inseridos.
 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int[] numeros = new int[5];

        try (Scanner scanner = new Scanner(System.in)) {
            for (int i = 0; i < numeros.length; i++) {
                System.out.println("Digite o " + (i + 1) + "º número inteiro:");
                while (!scanner.hasNextInt()) {
                    if (!scanner.hasNext()) {
                        return;
                    }
                    scanner.next();
                    System.out.println("Entrada inválida. Digite um número inteiro:");
                }
                numeros[i] = scanner.nextInt();
            }
        }

        long soma = somar(numeros);
        double media = (double) soma / numeros.length;
        System.out.println("Soma: " + soma);
        System.out.println("Média: " + media);
    }

    private static long somar(int[] numeros) {
        long soma = 0;
        for (int numero : numeros) {
            soma += numero;
        }
        return soma;
    }
}
