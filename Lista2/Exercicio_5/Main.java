/*
 * Exercício 05
 *
 * Escreva um programa que separa a string em duas metades e imprime a
 * primeira parte.
 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DividirString dividirString = new DividirString();
        System.out.println("Digite uma string:");
        if (scanner.hasNextLine()) {
            String texto = scanner.nextLine();
            System.out.println("Primeira metade: " + dividirString.primeiraMetade(texto));
        }

        scanner.close();
    }
}
