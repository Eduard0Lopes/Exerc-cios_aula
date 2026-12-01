package Exercicios_Parte_7.Exercicio_6;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ContaBancaria conta = new ContaBancaria(500.0);

        System.out.printf("Saldo inicial: R$ %.2f%n", conta.getSaldo());
        System.out.print("Digite o valor do saque: ");

        try {
            double valor = scanner.nextDouble();
            conta.sacar(valor);
            System.out.printf("Saque realizado com sucesso. Saldo atual: R$ %.2f%n", conta.getSaldo());
        } catch (SaldoInsuficienteException | IllegalArgumentException e) {
            System.out.println("Erro na operação: " + e.getMessage());
        } catch (InputMismatchException e) {
            System.out.println("Erro de entrada: digite um valor numérico válido.");
        } finally {
            scanner.close();
        }
    }
}
