/*
 * Exercício 03
 *
 * Crie a interface Tributavel com calculaTributos(), que retorna double.
 * ContaCorrente paga 1% do saldo e SeguroDeVida paga R$ 42,00.
 * ContaPoupanca retorna zero e fica fora do gerenciador. As contas herdam
 * de Conta, com saldo, sacar, depositar e obterSaldo. Crie TestaTributavel
 * e um GerenciadorDeImpostoDeRenda que soma os tributos pelo método
 * adicionar(Tributavel).
 */
package exercicio03;

public class TestaTributavel {
    public static void main(String[] args) {
        ContaCorrente corrente = new ContaCorrente(1000);
        corrente.depositar(250);
        corrente.sacar(50);

        ContaPoupanca poupanca = new ContaPoupanca(800);
        SeguroDeVida seguro = new SeguroDeVida();
        GerenciadorDeImpostoDeRenda gerenciador = new GerenciadorDeImpostoDeRenda();
        gerenciador.adicionar(corrente);
        gerenciador.adicionar(seguro);

        System.out.printf("Saldo da conta corrente: R$ %.2f%n", corrente.obterSaldo());
        System.out.printf("Tributo da conta corrente: R$ %.2f%n", corrente.calculaTributos());
        System.out.printf("Tributo da poupança: R$ %.2f%n", poupanca.calculaTributos());
        System.out.printf("Tributo do seguro de vida: R$ %.2f%n", seguro.calculaTributos());
        System.out.printf("Total dos tributos: R$ %.2f%n", gerenciador.obterTotalTributos());
    }
}
