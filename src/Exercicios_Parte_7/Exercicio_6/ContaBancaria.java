package Exercicios_Parte_7.Exercicio_6;

public class ContaBancaria {
    private double saldo;

    public ContaBancaria(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    public double getSaldo() {
        return saldo;
    }

    public void sacar(double valor) throws SaldoInsuficienteException {
        if (valor <= 0) {
            throw new IllegalArgumentException("O valor do saque deve ser maior que zero.");
        }
        if (valor > saldo) {
            throw new SaldoInsuficienteException(
                    String.format("Saldo insuficiente para sacar R$ %.2f. Saldo atual: R$ %.2f.", valor, saldo)
            );
        }
        saldo -= valor;
    }
}
