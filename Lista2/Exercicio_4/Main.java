/*
 * Exercício 04
 *
 * Implemente uma calculadora, onde o usuário deve entrar com 2 números e
 * escolher a operação que deseja realizar. Durante a execução o programa
 * deve perguntar ao usuário se ele deseja continuar, se ele não quiser,
 * deve digitar “n” para o programa encerrar.
 */
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculadora calculadora = new Calculadora();
        String continuar = "s";

        while (continuar.equalsIgnoreCase("s")) {
            try {
                System.out.println("Digite o primeiro número:");
                if (!scanner.hasNext()) {
                    break;
                }
                double primeiro = Double.parseDouble(scanner.next().replace(',', '.'));

                System.out.println("Digite o segundo número:");
                if (!scanner.hasNext()) {
                    break;
                }
                double segundo = Double.parseDouble(scanner.next().replace(',', '.'));

                System.out.println("Escolha a operação (+, -, *, /):");
                if (!scanner.hasNext()) {
                    break;
                }
                String operacao = scanner.next();
                imprimirResultado(calculadora, primeiro, segundo, operacao);
            } catch (NumberFormatException erro) {
                System.out.println("Digite um número válido.");
            }

            do {
                System.out.println("Deseja continuar? (s/n)");
                if (!scanner.hasNext()) {
                    scanner.close();
                    return;
                }
                continuar = scanner.next();
            } while (!continuar.equalsIgnoreCase("s") && !continuar.equalsIgnoreCase("n"));
        }

        scanner.close();
    }

    private static void imprimirResultado(Calculadora calculadora, double primeiro,
                                          double segundo, String operacao) {
        double resultado;
        switch (operacao) {
            case "+":
                resultado = calculadora.somar(primeiro, segundo);
                break;
            case "-":
                resultado = calculadora.subtrair(primeiro, segundo);
                break;
            case "*":
                resultado = calculadora.multiplicar(primeiro, segundo);
                break;
            case "/":
                if (segundo == 0) {
                    System.out.println("Não é possível dividir por zero.");
                    return;
                }
                resultado = calculadora.dividir(primeiro, segundo);
                break;
            default:
                System.out.println("Operação inválida.");
                return;
        }

        System.out.println("Resultado: " + resultado);
    }
}