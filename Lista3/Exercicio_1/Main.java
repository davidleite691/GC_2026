/*
 * Exercício 01 — Conta Bancária
 *
 * Crie a classe ContaBancaria com nome, CPF, identificador da conta,
 * banco, endereço, saldo e horário atual. Implemente saque, depósito, PIX
 * e transferência para outra conta das 8h às 19h, com verificação de saldo
 * e mensagens de erro. Exiba o saldo, o horário e as informações da conta.
 *
 * Valide o CPF, registre as transações e permita consultar o histórico.
 * Use um construtor para os dados iniciais e permita alterar o endereço.
 * Desconte uma taxa mensal no primeiro dia do mês, acrescente juros
 * mensais ao saldo e permita encerrar a conta, zerando o saldo e
 * bloqueando novas operações.
 */
public class Main {
    public static void main(String[] args) {
        ContaBancaria conta = new ContaBancaria("Ana", "529.982.247-25", "001",
                                               "Banco Exemplo", "Rua A, 10", 500, 10);
        ContaBancaria destino = new ContaBancaria("Bruno", "111.444.777-35", "002",
                                                 "Banco Exemplo", "Rua B, 20", 100, 5);

        conta.calcularJuros(1.0);
        conta.deposito(150);
        conta.saque(50);
        conta.pix(25);
        conta.pix(destino, 30);
        conta.transferencia(destino, 100);
        conta.alterarEndereco("Rua C, 30");

        conta.verificarInformacoes();
        destino.verificarSaldo();
        conta.verificarHorario();
        conta.exibirHistorico();
        destino.exibirHistorico();

        conta.fecharConta();
        conta.deposito(50);
        conta.verificarSaldo();
    }
}
