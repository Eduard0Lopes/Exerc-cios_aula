package Exercicios_Parte_4.Exercicio_3;

public class Conta {
    protected double saldo;

    public Conta(double saldoInicial) {
        this.saldo = Math.max(0.0, saldoInicial);
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo += valor;
        }
    }

    public boolean sacar(double valor) {
        if (valor > 0 && saldo >= valor) {
            saldo -= valor;
            return true;
        }
        return false;
    }

    public double obterSaldo() {
        return saldo;
    }
}
