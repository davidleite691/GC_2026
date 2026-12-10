/*
 * Exercício 02
 *
 * Crie a classe abstrata FormaGeometrica com pelo menos dois atributos e o
 * método abstrato calcularArea(). Implemente Retangulo, Circulo,
 * Triangulo, Quadrado e Losango. Na classe Principal, percorra uma lista
 * com as cinco formas e exiba suas áreas usando polimorfismo.
 */
package exercicio02;

public class Quadrado extends FormaGeometrica {
    private final double lado;

    public Quadrado(String cor, double lado) {
        super("Quadrado", cor);
        validarMedida(lado);
        this.lado = lado;
    }

    @Override
    public double calcularArea() {
        return lado * lado;
    }
}
