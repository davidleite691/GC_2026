/*
 * Exercício 05 — Fila de impressão
 *
 * Use uma LinkedList para adicionar documentos à fila e simular a
 * impressão. Crie uma classe Impressao com nome e número de páginas.
 */
public class Impressao {
    private final String nome;
    private final int numeroDePaginas;

    public Impressao(String nome, int numeroDePaginas) {
        this.nome = nome;
        this.numeroDePaginas = numeroDePaginas;
    }

    @Override
    public String toString() {
        return nome + " (" + numeroDePaginas + " página(s))";
    }
}
