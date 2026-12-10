/*
 * Exercício 01
 *
 * Crie a classe abstrata Veiculo com marca, modelo e ano e o método
 * abstrato calcularCustoViagem(int distancia). Crie Carro e Moto como
 * subclasses. O carro custa R$ 0,20 por quilômetro e a moto, R$ 0,15 por
 * quilômetro.
 */
public class Main {
    public static void main(String[] args) {
        int distancia = 100;
        Veiculo carro = new Carro("Fiat", "Argo", 2023);
        Veiculo moto = new Moto("Honda", "CG 160", 2024);

        exibirCusto(carro, distancia);
        exibirCusto(moto, distancia);
    }

    private static void exibirCusto(Veiculo veiculo, int distancia) {
        System.out.printf("%s: R$ %.2f para %d km%n",
                          veiculo, veiculo.calcularCustoViagem(distancia), distancia);
    }
}
