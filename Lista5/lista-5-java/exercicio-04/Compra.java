/*
 * Exercício 04 — Lista de compras
 *
 * Use um ArrayList para adicionar, remover e exibir itens da lista de
 * compras. Crie uma classe Compra com nome e data de validade.
 */
package exercicio04;

public class Compra {
    private final String nome;
    private final String dataDeValidade;

    public Compra(String nome, String dataDeValidade) {
        this.nome = nome;
        this.dataDeValidade = dataDeValidade;
    }

    @Override
    public String toString() {
        return nome + " | Validade: " + dataDeValidade;
    }
}
