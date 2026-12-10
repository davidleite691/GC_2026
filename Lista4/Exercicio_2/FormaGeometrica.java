/*
 * Exercício 02
 *
 * Crie a classe abstrata FormaGeometrica com pelo menos dois atributos e o
 * método abstrato calcularArea(). Implemente Retangulo, Circulo,
 * Triangulo, Quadrado e Losango. Na classe Principal, percorra uma lista
 * com as cinco formas e exiba suas áreas usando polimorfismo.
 */
package exercicio02;

public abstract class FormaGeometrica {
    private final String nome;
    private final String cor;

    protected FormaGeometrica(String nome, String cor) {
        this.nome = nome;
        this.cor = cor;
    }

    public String getNome() {
        return nome;
    }

    public String getCor() {
        return cor;
    }

    public abstract double calcularArea();

    protected static void validarMedida(double medida) {
        if (!Double.isFinite(medida) || medida <= 0) {
            throw new IllegalArgumentException("A medida deve ser positiva e finita.");
        }
    }
}
