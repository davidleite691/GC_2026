/*
 * Exercício 02 — Busca em um array
 *
 * Gere um array com dez inteiros aleatórios de 1 a 100. Peça ao usuário um
 * inteiro e informe se ele está presente no array.
 */
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int[] numeros = gerarNumeros();

        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Digite um número inteiro para procurar:");
            while (!scanner.hasNextInt()) {
                if (!scanner.hasNext()) {
                    return;
                }
                scanner.next();
                System.out.println("Entrada inválida. Digite um número inteiro:");
            }

            int numeroProcurado = scanner.nextInt();
            if (contem(numeros, numeroProcurado)) {
                System.out.println("Número encontrado no array.");
            } else {
                System.out.println("Número não encontrado no array.");
            }
        }

        System.out.print("Números sorteados:");
        for (int numero : numeros) {
            System.out.print(" " + numero);
        }
        System.out.println();
    }

    private static int[] gerarNumeros() {
        int[] numeros = new int[10];
        Random random = new Random();
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = random.nextInt(100) + 1;
        }
        return numeros;
    }

    private static boolean contem(int[] numeros, int numeroProcurado) {
        for (int numero : numeros) {
            if (numero == numeroProcurado) {
                return true;
            }
        }
        return false;
    }
}
