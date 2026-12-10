/*
 * Exercício 02
 *
 * Crie a classe abstrata FormaGeometrica com pelo menos dois atributos e o
 * método abstrato calcularArea(). Implemente Retangulo, Circulo,
 * Triangulo, Quadrado e Losango. Na classe Principal, percorra uma lista
 * com as cinco formas e exiba suas áreas usando polimorfismo.
 */
package exercicio02;

public class Losango extends FormaGeometrica {
    private final double diagonalMaior;
    private final double diagonalMenor;

    public Losango(String cor, double diagonalMaior, double diagonalMenor) {
        super("Losango", cor);
        validarMedida(diagonalMaior);
        validarMedida(diagonalMenor);
        this.diagonalMaior = diagonalMaior;
        this.diagonalMenor = diagonalMenor;
    }

    @Override
    public double calcularArea() {
        return diagonalMaior * diagonalMenor / 2;
    }
}
