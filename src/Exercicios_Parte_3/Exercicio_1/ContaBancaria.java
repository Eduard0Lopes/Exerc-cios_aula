package Exercicios_Parte_3.Exercicio_1;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class ContaBancaria {
    private String nome;
    private String cpf;
    private String identificadorConta;
    private String banco;
    private String endereco;
    private double saldo;
    private LocalDateTime horarioAtual;

    private boolean contaAtiva;
    private double taxaManutencaoMensal;
    private LocalDate ultimaCobrancaManutencao;
    private LocalDate ultimaAplicacaoJuros;
    private List<String> historicoTransacoes;

    public ContaBancaria(
            String nome,
            String cpf,
            String identificadorConta,
            String banco,
            String endereco,
            double saldoInicial,
            LocalDateTime horarioInicial,
            double taxaManutencaoMensal
    ) {
        this.nome = nome;
        if (!validarCpf(cpf)) {
            throw new IllegalArgumentException("CPF inválido: " + cpf);
        }
        this.cpf = formatarCpf(cpf);
        this.identificadorConta = identificadorConta;
        this.banco = banco;
        this.endereco = endereco;
        this.saldo = Math.max(0.0, saldoInicial);
        this.horarioAtual = horarioInicial != null ? horarioInicial : LocalDateTime.now();
        this.taxaManutencaoMensal = Math.max(0.0, taxaManutencaoMensal);
        this.contaAtiva = true;
        this.historicoTransacoes = new ArrayList<>();

        registrarTransacao("Conta aberta com saldo inicial de R$ " + String.format("%.2f", this.saldo));
    }

    public void atualizarHorario(LocalDateTime novoHorario) {
        if (novoHorario == null) {
            System.out.println("Erro: horário inválido.");
            return;
        }
        this.horarioAtual = novoHorario;
        processarRotinasMensais();
    }

    private void processarRotinasMensais() {
        if (!contaAtiva || horarioAtual == null) {
            return;
        }
        LocalDate dataAtual = horarioAtual.toLocalDate();

        if (dataAtual.getDayOfMonth() == 1 && taxaManutencaoMensal > 0) {
            boolean jaCobrouNesteMes = ultimaCobrancaManutencao != null
                    && ultimaCobrancaManutencao.getYear() == dataAtual.getYear()
                    && ultimaCobrancaManutencao.getMonth() == dataAtual.getMonth();

            if (!jaCobrouNesteMes) {
                if (saldo >= taxaManutencaoMensal) {
                    saldo -= taxaManutencaoMensal;
                    ultimaCobrancaManutencao = dataAtual;
                    registrarTransacao("Taxa de manutenção mensal: -R$ " + String.format("%.2f", taxaManutencaoMensal));
                } else {
                    registrarTransacao("Falha na cobrança da taxa de manutenção (saldo insuficiente)");
                }
            }
        }
    }

    private boolean podeOperar(double valor) {
        if (!contaAtiva) {
            System.out.println("Erro: a conta está encerrada e não permite operações.");
            return false;
        }
        if (valor <= 0) {
            System.out.println("Erro: o valor deve ser maior que zero.");
            return false;
        }
        return true;
    }

    private void registrarTransacao(String descricao) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String timestamp = horarioAtual != null
                ? horarioAtual.format(formatter)
                : LocalDateTime.now().format(formatter);
        historicoTransacoes.add("[" + timestamp + "] " + descricao);
    }

    public void saque(double valor) {
        if (!podeOperar(valor)) {
            return;
        }
        if (saldo < valor) {
            System.out.println("Erro: saldo insuficiente para realizar o saque.");
            return;
        }
        saldo -= valor;
        registrarTransacao("Saque: -R$ " + String.format("%.2f", valor));
        System.out.println("Saque de R$ " + String.format("%.2f", valor) + " realizado com sucesso.");
    }

    public void deposito(double valor) {
        if (!podeOperar(valor)) {
            return;
        }
        saldo += valor;
        registrarTransacao("Depósito: +R$ " + String.format("%.2f", valor));
        System.out.println("Depósito de R$ " + String.format("%.2f", valor) + " realizado com sucesso.");
    }

    public void pix(double valor) {
        if (!podeOperar(valor)) {
            return;
        }
        if (saldo < valor) {
            System.out.println("Erro: saldo insuficiente para realizar o PIX.");
            return;
        }
        saldo -= valor;
        registrarTransacao("PIX enviado: -R$ " + String.format("%.2f", valor));
        System.out.println("PIX de R$ " + String.format("%.2f", valor) + " realizado com sucesso.");
    }

    public void transferencia(ContaBancaria destino, double valor) {
        if (!podeOperar(valor)) {
            return;
        }
        if (destino == null || !destino.contaAtiva) {
            System.out.println("Erro: conta de destino inválida ou encerrada.");
            return;
        }

        LocalTime hora = horarioAtual.toLocalTime();
        LocalTime inicioPermitido = LocalTime.of(8, 0);
        LocalTime fimPermitido = LocalTime.of(19, 0);

        if (hora.isBefore(inicioPermitido) || hora.isAfter(fimPermitido)) {
            System.out.println("Erro: transferências só são permitidas entre 08:00 e 19:00.");
            return;
        }

        if (saldo < valor) {
            System.out.println("Erro: saldo insuficiente para realizar a transferência.");
            return;
        }

        this.saldo -= valor;
        destino.saldo += valor;

        registrarTransacao("Transferência enviada para conta " + destino.identificadorConta
                + ": -R$ " + String.format("%.2f", valor));
        destino.registrarTransacao("Transferência recebida da conta " + this.identificadorConta
                + ": +R$ " + String.format("%.2f", valor));

        System.out.println("Transferência de R$ " + String.format("%.2f", valor)
                + " para a conta " + destino.identificadorConta + " concluída.");
    }

    public void verificarSaldo() {
        System.out.printf("Saldo atual da conta (%s): R$ %.2f%n", identificadorConta, saldo);
    }

    public void verificarHorario() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        System.out.println("Horário atual: " + horarioAtual.format(formatter));
    }

    public void verificarInformacoes() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        System.out.println("=== INFORMAÇÕES DA CONTA BANCÁRIA ===");
        System.out.println("Status: " + (contaAtiva ? "Ativa" : "Encerrada"));
        System.out.println("Banco: " + banco);
        System.out.println("Identificador da Conta: " + identificadorConta);
        System.out.println("Titular: " + nome);
        System.out.println("CPF: " + cpf);
        System.out.println("Endereço: " + endereco);
        System.out.printf("Saldo: R$ %.2f%n", saldo);
        System.out.println("Horário Atual: " + horarioAtual.format(formatter));
        System.out.printf("Taxa de Manutenção Mensal: R$ %.2f%n", taxaManutencaoMensal);
    }

    public static boolean validarCpf(String cpf) {
        if (cpf == null) {
            return false;
        }
        String numeros = cpf.replaceAll("\\D", "");
        if (numeros.length() != 11 || numeros.matches("(\\d)\\1{10}")) {
            return false;
        }

        try {
            int soma1 = 0;
            for (int i = 0; i < 9; i++) {
                soma1 += (numeros.charAt(i) - '0') * (10 - i);
            }
            int digito1 = 11 - (soma1 % 11);
            if (digito1 >= 10) {
                digito1 = 0;
            }

            int soma2 = 0;
            for (int i = 0; i < 10; i++) {
                soma2 += (numeros.charAt(i) - '0') * (11 - i);
            }
            int digito2 = 11 - (soma2 % 11);
            if (digito2 >= 10) {
                digito2 = 0;
            }

            return digito1 == (numeros.charAt(9) - '0')
                    && digito2 == (numeros.charAt(10) - '0');
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private String formatarCpf(String cpf) {
        String n = cpf.replaceAll("\\D", "");
        return n.substring(0, 3) + "." + n.substring(3, 6) + "."
                + n.substring(6, 9) + "-" + n.substring(9, 11);
    }

    public void exibirHistoricoTransacoes() {
        System.out.println("=== HISTÓRICO DE TRANSAÇÕES (" + identificadorConta + ") ===");
        if (historicoTransacoes.isEmpty()) {
            System.out.println("Nenhuma transação registrada.");
            return;
        }
        for (String registro : historicoTransacoes) {
            System.out.println(registro);
        }
    }

    public void alterarEndereco(String novoEndereco) {
        if (!contaAtiva) {
            System.out.println("Erro: não é possível alterar o endereço de uma conta encerrada.");
            return;
        }
        if (novoEndereco == null || novoEndereco.trim().isEmpty()) {
            System.out.println("Erro: endereço inválido.");
            return;
        }
        this.endereco = novoEndereco.trim();
        registrarTransacao("Endereço atualizado para: " + this.endereco);
        System.out.println("Endereço atualizado com sucesso.");
    }

    public void calcularJuros(double taxa) {
        if (!contaAtiva) {
            System.out.println("Erro: conta encerrada.");
            return;
        }
        if (taxa < 0) {
            System.out.println("Erro: a taxa de juros não pode ser negativa.");
            return;
        }
        LocalDate dataAtual = horarioAtual.toLocalDate();
        boolean jaAplicouNesteMes = ultimaAplicacaoJuros != null
                && ultimaAplicacaoJuros.getYear() == dataAtual.getYear()
                && ultimaAplicacaoJuros.getMonth() == dataAtual.getMonth();

        if (jaAplicouNesteMes) {
            System.out.println("Juros mensais já aplicados neste mês.");
            return;
        }

        double juros = saldo * (taxa / 100.0);
        saldo += juros;
        ultimaAplicacaoJuros = dataAtual;
        registrarTransacao("Juros mensais (" + taxa + "%): +R$ " + String.format("%.2f", juros));
        System.out.printf("Juros de R$ %.2f aplicados ao saldo.%n", juros);
    }

    public void fecharConta() {
        if (!contaAtiva) {
            System.out.println("A conta já está encerrada.");
            return;
        }
        if (saldo > 0) {
            registrarTransacao("Saldo zerado no encerramento da conta: -R$ " + String.format("%.2f", saldo));
            saldo = 0.0;
        }
        contaAtiva = false;
        registrarTransacao("Conta encerrada.");
        System.out.println("Conta " + identificadorConta + " encerrada com sucesso.");
    }
}