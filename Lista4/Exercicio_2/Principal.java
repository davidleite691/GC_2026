/*
 * Exercício 02
 *
 * Crie a classe abstrata FormaGeometrica com pelo menos dois atributos e o
 * método abstrato calcularArea(). Implemente Retangulo, Circulo,
 * Triangulo, Quadrado e Losango. Na classe Principal, percorra uma lista
 * com as cinco formas e exiba suas áreas usando polimorfismo.
 */
package exercicio02;

import java.util.ArrayList;
import java.util.List;

public class Principal {
    public static void main(String[] args) {
        List<FormaGeometrica> formas = new ArrayList<>();
        formas.add(new Retangulo("azul", 4, 3));
        formas.add(new Circulo("vermelho", 2));
        formas.add(new Triangulo("verde", 6, 4));
        formas.add(new Quadrado("amarelo", 5));
        formas.add(new Losango("roxo", 8, 6));

        for (FormaGeometrica forma : formas) {
            System.out.printf("%s (%s): área = %.2f%n",
                              forma.getNome(), forma.getCor(), forma.calcularArea());
        }
    }
}
