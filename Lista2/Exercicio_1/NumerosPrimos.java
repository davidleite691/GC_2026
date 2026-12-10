/*
 * Exercício 01
 *
 * Crie um programa que determine e escreva os números primos compreendidos
 * entre um intervalo fornecido pelo usuário.
 */
import java.util.ArrayList;
import java.util.List;

public class NumerosPrimos {
    public List<Integer> encontrarPrimos(int inicio, int fim) {
        if (inicio > fim) {
            int temporario = inicio;
            inicio = fim;
            fim = temporario;
        }

        if (inicio < 2) {
            inicio = 2;
        }

        List<Integer> primos = new ArrayList<>();
        // O contador long permite avançar depois do maior valor de int.
        for (long numero = inicio; numero <= fim; numero++) {
            if (ehPrimo((int) numero)) {
                primos.add((int) numero);
            }
        }

        return primos;
    }

    private boolean ehPrimo(int numero) {
        for (int divisor = 2; (long) divisor * divisor <= numero; divisor++) {
            if (numero % divisor == 0) {
                return false;
            }
        }

        return true;
    }
}