/*
 * Exercício 04
 *
 * Implemente uma calculadora, onde o usuário deve entrar com 2 números e
 * escolher a operação que deseja realizar. Durante a execução o programa
 * deve perguntar ao usuário se ele deseja continuar, se ele não quiser,
 * deve digitar “n” para o programa encerrar.
 */
public class Calculadora {
    public double somar(double primeiro, double segundo) {
        return primeiro + segundo;
    }

    public double subtrair(double primeiro, double segundo) {
        return primeiro - segundo;
    }

    public double multiplicar(double primeiro, double segundo) {
        return primeiro * segundo;
    }

    public double dividir(double primeiro, double segundo) {
        return primeiro / segundo;
    }
}