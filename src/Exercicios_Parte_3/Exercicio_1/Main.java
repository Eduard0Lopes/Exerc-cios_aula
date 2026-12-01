package Exercicios_Parte_3.Exercicio_1;
import java.time.LocalDateTime;

public class Main {
    public static void main(String[] args) {
        LocalDateTime inicio = LocalDateTime.of(2026, 3, 15, 10, 30, 0);
        ContaBancaria conta1 = new ContaBancaria(
                "Ana Souza",
                "52998224725",
                "0001-9",
                "Banco Central Exemplo",
                "Rua das Flores, 120",
                1500.00,
                inicio,
                25.00
        );

        ContaBancaria conta2 = new ContaBancaria(
                "Bruno Lima",
                "11144477735",
                "0002-7",
                "Banco Central Exemplo",
                "Av. Paulista, 1000",
                500.00,
                inicio,
                15.00
        );

        conta1.verificarInformacoes();
        conta1.deposito(300.00);
        conta1.saque(200.00);
        conta1.pix(150.00);
        conta1.transferencia(conta2, 400.00);

        conta1.atualizarHorario(LocalDateTime.of(2026, 3, 15, 20, 15, 0));
        conta1.transferencia(conta2, 100.00);

        conta1.atualizarHorario(LocalDateTime.of(2026, 4, 1, 9, 0, 0));
        conta1.calcularJuros(1.5);
        conta1.alterarEndereco("Rua Nova, 450 - Apto 12");
        conta1.verificarSaldo();
        conta1.verificarHorario();
        conta1.exibirHistoricoTransacoes();

        conta2.fecharConta();
        conta2.verificarSaldo();
        conta2.deposito(50.00);
    }
}