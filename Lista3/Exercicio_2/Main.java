/*
 * Exercício 02 — Círculo
 *
 * Crie a classe Circulo com o atributo raio. Implemente calcularArea() e
 * calcularCircunferencia(). Crie objetos e exiba os resultados.
 *
 * Inicialize o raio pelo construtor e permita alterá-lo com
 * definirRaio(double novoRaio), mantendo-o positivo. Implemente toString()
 * com raio, área e circunferência. Compare círculos pelo raio, calcule o
 * diâmetro e a área sombreada entre círculos concêntricos com raios
 * diferentes. Permita criar um círculo com coordenadas x e y e um raio.
 */
package exercicio02;

public class Main {
    public static void main(String[] args) {
        Circulo primeiro = new Circulo(5);
        Circulo segundo = new Circulo(2, 3, 2);
        Circulo terceiro = new Circulo(2, 3, 5);

        System.out.println(primeiro);
        System.out.println(segundo);
        System.out.println(terceiro);
        System.out.printf("Diâmetro do primeiro círculo: %.2f%n", primeiro.calcularDiametro());
        System.out.println("Primeiro e terceiro têm o mesmo raio? " + primeiro.temMesmoRaio(terceiro));
        System.out.printf("Área sombreada entre o segundo e o terceiro: %.2f%n",
                          segundo.calcularAreaSombreada(terceiro));

        segundo.definirRaio(3);
        System.out.println("Segundo círculo com o novo raio:");
        System.out.println(segundo);
    }
}
