/*
 * A Base dos Autobots
 * Corrija o projeto para somar Energon, buscar pelo nome, reparar e classificar
 * Autobots. Aplique boas práticas e documente as regras de negócio.
 */
package com.cybertron.autobot;

/**
 * Mantém o nível e as reservas de Energon de um Autobot. A alteração das
 * reservas passa pela própria classe para que a regra de reparo seja respeitada.
 */
public class Autobot {
    private static final int NIVEL_MINIMO = 1;
    private static final int NIVEL_MAXIMO = 10;
    private static final double ENERGON_POR_REPARO = 100.0;

    private final String nome;
    private double energon;
    private final int nivel;

    /**
     * Cadastra um Autobot. Um saldo negativo representa uma unidade com falha
     * de Energon e ainda pode ser registrado para aparecer no relatório.
     *
     * @param nome nome usado para identificar o Autobot na base
     * @param energon quantidade inicial de Energon
     * @param nivel nível de experiência, de 1 a 10
     * @throws IllegalArgumentException se o nível estiver fora de 1 a 10
     */
    public Autobot(String nome, double energon, int nivel) {
        if (nivel < NIVEL_MINIMO || nivel > NIVEL_MAXIMO) {
            throw new IllegalArgumentException("O nível deve estar entre 1 e 10.");
        }

        this.nome = nome;
        this.energon = energon;
        this.nivel = nivel;
    }

    public String getNome() {
        return nome;
    }

    public double getEnergon() {
        return energon;
    }

    public int getNivel() {
        return nivel;
    }

    /**
     * Acrescenta 100 unidades de Energon. Um saldo negativo exige atenção
     * antes de receber o reparo padrão.
     *
     * @throws IllegalStateException se o Energon estiver negativo
     */
    public void reparar() {
        if (energon < 0) {
            throw new IllegalStateException("Energon negativo para " + nome + ".");
        }
        energon += ENERGON_POR_REPARO;
    }
}
