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

public abstract class Conta {
    private double saldo;

    protected Conta(double saldoInicial) {
        if (!Double.isFinite(saldoInicial) || saldoInicial < 0) {
            throw new IllegalArgumentException("Saldo inicial inválido.");
        }
        this.saldo = saldoInicial;
    }

    public double sacar(double valor) {
        validarValor(valor);
        if (valor > saldo) {
            throw new IllegalArgumentException("Saldo insuficiente.");
        }
        saldo -= valor;
        return saldo;
    }

    public double depositar(double valor) {
        validarValor(valor);
        if (!Double.isFinite(saldo + valor)) {
            throw new IllegalArgumentException("O saldo excederia o valor permitido.");
        }
        saldo += valor;
        return saldo;
    }

    public double obterSaldo() {
        return saldo;
    }

    private void validarValor(double valor) {
        if (!Double.isFinite(valor) || valor <= 0) {
            throw new IllegalArgumentException("O valor deve ser positivo e finito.");
        }
    }
}
