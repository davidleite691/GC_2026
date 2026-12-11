/*
 * Exercício 06 — Reservas de passagens
 *
 * Use uma LinkedList para reservar passagens, cancelar reservas e exibir a
 * lista. Crie uma classe Reserva com nome, local, CPF da pessoa que
 * reservou, data de entrada e data de saída.
 */

public class Reserva {
    private final String nome;
    private final String local;
    private final String cpf;
    private final String dataDeEntrada;
    private final String dataDeSaida;

    public Reserva(String nome, String local, String cpf, String dataDeEntrada, String dataDeSaida) {
        this.nome = nome;
        this.local = local;
        this.cpf = cpf;
        this.dataDeEntrada = dataDeEntrada;
        this.dataDeSaida = dataDeSaida;
    }

    @Override
    public String toString() {
        return nome + " | Local: " + local + " | CPF: " + cpf
                + " | Entrada: " + dataDeEntrada + " | Saída: " + dataDeSaida;
    }
}
