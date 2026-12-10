/*
 * A Base dos Autobots
 * Corrija o projeto para somar Energon, buscar pelo nome, reparar e classificar
 * Autobots. Aplique boas práticas e documente as regras de negócio.
 */
package com.cybertron.autobot;

import java.util.ArrayList;
import java.util.List;

/**
 * Organiza o cadastro da base em memória e reúne as consultas usadas pelo
 * painel. Cada Autobot controla as mudanças no próprio Energon.
 */
public class GerenciadorAutobots {
    private static final double LIMITE_ELITE = 500.0;
    private static final double LIMITE_PADRAO = 200.0;

    private final List<Autobot> autobots = new ArrayList<>();

    public void adicionar(Autobot autobot) {
        autobots.add(autobot);
    }

    /**
     * Soma as reservas para o painel, incluindo as unidades indisponíveis.
     *
     * @return total de Energon ou zero se o cadastro estiver vazio
     */
    public double calcularEnergonTotal() {
        double total = 0;
        for (Autobot autobot : autobots) {
            total += autobot.getEnergon();
        }
        return total;
    }

    /**
     * Busca pelo texto exato do nome. Em caso de nomes iguais, retorna
     * o primeiro cadastro para manter a ordem de inclusão.
     *
     * @param nome texto a procurar, com distinção entre maiúsculas e minúsculas
     * @return primeiro Autobot com esse nome ou null se não houver
     */
    public Autobot buscar(String nome) {
        for (Autobot autobot : autobots) {
            if (autobot.getNome().equals(nome)) {
                return autobot;
            }
        }
        return null;
    }

    /**
     * Solicita o reparo padrão e deixa o painel decidir como exibir a falha.
     *
     * @param autobot unidade que deve receber Energon
     * @throws IllegalStateException se o Energon estiver negativo
     */
    public void reparar(Autobot autobot) {
        autobot.reparar();
    }

    /**
     * Traduz a reserva de Energon em uma categoria para o painel.
     * ELITE exige mais de 500. PADRAO cobre mais de 200 até 500.
     *
     * @param autobot unidade que será classificada
     * @return categoria conforme o Energon atual
     */
    public Classificacao classificar(Autobot autobot) {
        double energon = autobot.getEnergon();
        if (energon > LIMITE_ELITE) {
            return Classificacao.ELITE;
        }
        if (energon > LIMITE_PADRAO) {
            return Classificacao.PADRAO;
        }
        return Classificacao.RESERVA;
    }

    /**
     * Separa para a manutenção as unidades sem Energon suficiente para operar.
     * A lista retornada pode ser alterada sem remover unidades do cadastro.
     *
     * @return nova lista com Autobots cujo Energon é zero ou negativo
     */
    public List<Autobot> listarIndisponiveis() {
        List<Autobot> indisponiveis = new ArrayList<>();
        for (Autobot autobot : autobots) {
            if (autobot.getEnergon() <= 0) {
                indisponiveis.add(autobot);
            }
        }
        return indisponiveis;
    }
}
