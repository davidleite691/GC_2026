/*
 * Exercício 07
 *
 * Crie um jogo de adivinhação para descobrir quantos soldados os 300
 * espartanos irão enfrentar. O usuário deve digitar um palpite. Se o
 * palpite for menor que 300.000, Leônidas deve dizer “Um pouco mais!”. Se
 * for maior, deve dizer “Um pouco menos!”. O jogo termina quando o usuário
 * acerta.
 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        JogoAdivinhacao jogo = new JogoAdivinhacao(300000);

        System.out.println("Quantos inimigos os 300 espartanos enfrentarão?");
        while (true) {
            System.out.println("Digite seu palpite:");
            if (!scanner.hasNext()) {
                break;
            }
            if (!scanner.hasNextInt()) {
                scanner.next();
                System.out.println("Digite um número inteiro, sem ponto de milhar.");
                continue;
            }

            int palpite = scanner.nextInt();
            if (jogo.acertou(palpite)) {
                System.out.println("Leônidas: Você acertou!");
                break;
            }

            System.out.println("Leônidas: " + jogo.dica(palpite));
        }

        scanner.close();
    }
}