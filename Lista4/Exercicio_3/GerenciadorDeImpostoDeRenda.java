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

public class GerenciadorDeImpostoDeRenda {
    private double totalTributos;

    public void adicionar(Tributavel bem) {
        totalTributos += bem.calculaTributos();
    }

    public double obterTotalTributos() {
        return totalTributos;
    }
}
