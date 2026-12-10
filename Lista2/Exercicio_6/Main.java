/* Exercício 06
 *
 * Escreva um programa que receba uma string do usuário e imprima ela ao
 * contrário.
 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite uma string:");
        if (scanner.hasNextLine()) {
            String texto = scanner.nextLine();
            String invertida = new StringBuilder(texto).reverse().toString();
            System.out.println("String invertida: " + invertida);
        }

        scanner.close();
    }
}