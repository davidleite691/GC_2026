import java.time.Clock;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class ContaBancaria {
    private final String nome;
    private final String cpf;
    private final String identificadorConta;
    private final String banco;
    private String endereco;
    private double saldo;
    private LocalTime horarioAtual;
    private final List<String> historico = new ArrayList<>();
    private final double taxaManutencao;
    private double taxaJuros;
    private boolean fechada;
    private LocalDate proximoFechamentoMensal;
    private final Clock relogio;

    public ContaBancaria(String nome, String cpf, String identificadorConta,
                         String banco, String endereco, double saldo, double taxaManutencao) {
        this(nome, cpf, identificadorConta, banco, endereco, saldo, taxaManutencao,
             Clock.systemDefaultZone());
    }

    ContaBancaria(String nome, String cpf, String identificadorConta, String banco,
                  String endereco, double saldo, double taxaManutencao, Clock relogio) {
        if (!cpfValido(cpf)) {
            throw new IllegalArgumentException("CPF inválido.");
        }
        if (!valorNaoNegativo(saldo) || !valorNaoNegativo(taxaManutencao)) {
            throw new IllegalArgumentException("Saldo inicial e taxa devem ser válidos e não negativos.");
        }

        this.nome = nome;
        this.cpf = cpf.replace(".", "").replace("-", "");
        this.identificadorConta = identificadorConta;
        this.banco = banco;
        this.endereco = endereco;
        this.saldo = saldo;
        this.taxaManutencao = taxaManutencao;
        this.relogio = relogio;

        LocalDateTime agora = LocalDateTime.now(relogio);
        horarioAtual = agora.toLocalTime();
        LocalDate hoje = agora.toLocalDate();
        proximoFechamentoMensal = hoje.withDayOfMonth(1);
        if (hoje.getDayOfMonth() != 1) {
            proximoFechamentoMensal = proximoFechamentoMensal.plusMonths(1);
        }
    }

    public void saque(double valor) {
        debitar("Saque", valor);
    }

    public void deposito(double valor) {
        if (podeMovimentar("Depósito", valor)) {
            saldo += valor;
            registrar("Depósito", valor);
        }
    }

    public void pix(double valor) {
        debitar("PIX enviado para fora do sistema", valor);
    }

    public void pix(ContaBancaria destino, double valor) {
        enviar(destino, valor, "PIX", false);
    }

    public void transferencia(ContaBancaria destino, double valor) {
        enviar(destino, valor, "Transferência", true);
    }

    private void enviar(ContaBancaria destino, double valor, String operacao,
                        boolean temRestricaoDeHorario) {
        if (!podeMovimentar(operacao, valor)) {
            return;
        }
        if (destino == null || destino == this || destino.fechada) {
            recusar(operacao, "conta de destino inválida ou fechada");
            return;
        }
        if (temRestricaoDeHorario && (horarioAtual.isBefore(LocalTime.of(8, 0))
                || horarioAtual.isAfter(LocalTime.of(19, 0)))) {
            recusar(operacao, "horário permitido das 08:00 às 19:00");
            return;
        }
        if (saldo < valor) {
            recusar(operacao, "saldo insuficiente");
            return;
        }

        destino.atualizarConta();
        saldo -= valor;
        destino.saldo += valor;
        registrar(operacao + " - envio para conta " + destino.identificadorConta, valor);
        destino.registrar(operacao + " - recebimento da conta " + identificadorConta, valor);
    }

    private void debitar(String operacao, double valor) {
        if (!podeMovimentar(operacao, valor)) {
            return;
        }
        if (saldo < valor) {
            recusar(operacao, "saldo insuficiente");
            return;
        }
        saldo -= valor;
        registrar(operacao, valor);
    }

    private boolean podeMovimentar(String operacao, double valor) {
        if (!contaAberta()) {
            return false;
        }
        atualizarConta();
        if (!Double.isFinite(valor) || valor <= 0) {
            recusar(operacao, "o valor deve ser positivo e finito");
            return false;
        }
        return true;
    }

    public void alterarEndereco(String novoEndereco) {
        if (contaAberta()) {
            atualizarConta();
            endereco = novoEndereco;
        }
    }

    public void calcularJuros(double taxa) {
        if (!contaAberta()) {
            return;
        }
        if (!valorNaoNegativo(taxa)) {
            System.out.println("A taxa de juros deve ser válida e não negativa.");
            return;
        }
        atualizarConta();
        taxaJuros = taxa;
    }

    public void fecharConta() {
        if (contaAberta()) {
            atualizarConta();
            saldo = 0;
            fechada = true;
            historico.add("Conta encerrada.");
        }
    }

    public void verificarSaldo() {
        atualizarConta();
        System.out.printf("Saldo: R$ %.2f%n", saldo);
    }

    public void verificarHorario() {
        atualizarConta();
        System.out.println("Horário atual: " + horarioAtual.withNano(0));
    }

    public void verificarInformacoes() {
        atualizarConta();
        System.out.println("Titular: " + nome);
        System.out.println("CPF: " + cpf);
        System.out.println("Conta: " + identificadorConta);
        System.out.println("Banco: " + banco);
        System.out.println("Endereço: " + endereco);
        System.out.printf("Saldo: R$ %.2f%n", saldo);
        System.out.println("Horário atual: " + horarioAtual.withNano(0));
        System.out.println("Situação: " + (fechada ? "fechada" : "aberta"));
    }

    public void exibirHistorico() {
        atualizarConta();
        System.out.println("Histórico da conta " + identificadorConta + ":");
        if (historico.isEmpty()) {
            System.out.println("Nenhuma transação registrada.");
        }
        for (String item : historico) {
            System.out.println(item);
        }
    }

    private void atualizarConta() {
        LocalDateTime agora = LocalDateTime.now(relogio);
        horarioAtual = agora.toLocalTime();
        LocalDate hoje = agora.toLocalDate();

        while (!fechada && !proximoFechamentoMensal.isAfter(hoje)) {
            if (taxaManutencao > 0) {
                saldo -= taxaManutencao;
                registrar(proximoFechamentoMensal + " - Manutenção mensal", taxaManutencao);
            }
            if (saldo > 0 && taxaJuros > 0) {
                double juros = saldo * (taxaJuros / 100);
                saldo += juros;
                registrar(proximoFechamentoMensal + " - Juros mensais", juros);
            }
            proximoFechamentoMensal = proximoFechamentoMensal.plusMonths(1);
        }
    }

    private boolean contaAberta() {
        if (fechada) {
            System.out.println("A conta está fechada.");
            return false;
        }
        return true;
    }

    private void registrar(String operacao, double valor) {
        historico.add(String.format("%s: R$ %.2f", operacao, valor));
    }

    private void recusar(String operacao, String motivo) {
        String mensagem = operacao + " - operação recusada: " + motivo + ".";
        historico.add(mensagem);
        System.out.println(mensagem);
    }

    private static boolean valorNaoNegativo(double valor) {
        return Double.isFinite(valor) && valor >= 0;
    }

    public static boolean cpfValido(String cpf) {
        if (cpf == null || !cpf.matches("[0-9]{11}|[0-9]{3}[.][0-9]{3}[.][0-9]{3}-[0-9]{2}")) {
            return false;
        }
        String digitos = cpf.replace(".", "").replace("-", "");
        boolean todosIguais = true;
        for (int i = 1; i < digitos.length(); i++) {
            if (digitos.charAt(i) != digitos.charAt(0)) {
                todosIguais = false;
                break;
            }
        }
        if (todosIguais) {
            return false;
        }

        return calcularDigito(digitos, 9) == digitos.charAt(9) - '0'
            && calcularDigito(digitos, 10) == digitos.charAt(10) - '0';
    }

    private static int calcularDigito(String digitos, int quantidade) {
        int soma = 0;
        for (int i = 0; i < quantidade; i++) {
            int digito = digitos.charAt(i) - '0';
            soma += digito * (quantidade + 1 - i);
        }
        int resto = soma % 11;
        if (resto < 2) {
            return 0;
        }
        return 11 - resto;
    }
}