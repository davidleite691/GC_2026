/*
 * Exercício 02
 *
 * Crie a classe abstrata FormaGeometrica com pelo menos dois atributos e o
 * método abstrato calcularArea(). Implemente Retangulo, Circulo,
 * Triangulo, Quadrado e Losango. Na classe Principal, percorra uma lista
 * com as cinco formas e exiba suas áreas usando polimorfismo.
 */
package exercicio02;

public class Circulo extends FormaGeometrica {
    private final double raio;

    public Circulo(String cor, double raio) {
        super("Círculo", cor);
        validarMedida(raio);
        this.raio = raio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * raio * raio;
    }
}
