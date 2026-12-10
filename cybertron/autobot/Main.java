/*
 * A Base dos Autobots
 * Execute a demonstração com os três Autobots do enunciado e confira a saída.
 */
package com.cybertron.autobot;

/** Monta a demonstração da base e apresenta os resultados no terminal. */
public class Main {
    public static void main(String[] args) {
        GerenciadorAutobots gerenciador = new GerenciadorAutobots();

        Autobot optimus = new Autobot("Optimus Prime", 850.0, 10);
        Autobot bumblebee = new Autobot("Bumblebee", 320.0, 5);
        Autobot ratchet = new Autobot("Ratchet", 180.0, 7);

        gerenciador.adicionar(optimus);
        gerenciador.adicionar(bumblebee);
        gerenciador.adicionar(ratchet);

        System.out.println("Energon total: " + gerenciador.calcularEnergonTotal());
        exibirBusca(gerenciador, "Bumblebee");
        exibirReparo(gerenciador, ratchet);
    }

    private static void exibirBusca(GerenciadorAutobots gerenciador, String nome) {
        Autobot encontrado = gerenciador.buscar(nome);
        if (encontrado == null) {
            System.out.println("Autobot não encontrado");
        } else {
            System.out.println("Encontrado: " + encontrado.getNome());
        }
    }

    private static void exibirReparo(GerenciadorAutobots gerenciador, Autobot autobot) {
        try {
            gerenciador.reparar(autobot);
        } catch (IllegalStateException erro) {
            System.err.println("Reparo recusado: " + erro.getMessage());
            return;
        }

        System.out.println("Energon do " + autobot.getNome() + ": " + autobot.getEnergon());
        System.out.println("Classificacao: " + gerenciador.classificar(autobot));
    }
}
