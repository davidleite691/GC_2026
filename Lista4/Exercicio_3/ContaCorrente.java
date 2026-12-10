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

public class ContaCorrente extends Conta implements Tributavel {
    public ContaCorrente(double saldoInicial) {
        super(saldoInicial);
    }

    @Override
    public double calculaTributos() {
        return obterSaldo() * 0.01;
    }
}
