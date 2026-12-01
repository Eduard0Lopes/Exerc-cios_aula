package Exercicios_Parte_7.Exercicio_3_e_4;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculadora calculadora = new Calculadora();

        int a = lerInteiro(scanner, "Digite o primeiro número inteiro: ");
        int b = lerInteiro(scanner, "Digite o segundo número inteiro: ");
        Operacao operacao = lerOperacao(scanner);

        try {
            int resultado = calculadora.calcular(operacao, a, b);
            System.out.println("Resultado (" + operacao + "): " + resultado);
        } catch (ArithmeticException | IllegalArgumentException e) {
            System.out.println("Erro no cálculo: " + e.getMessage());
        }

        scanner.close();
    }

    private static int lerInteiro(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                int valor = scanner.nextInt();
                scanner.nextLine();
                return valor;
            } catch (InputMismatchException e) {
                System.out.println("Erro: entrada inválida. Digite apenas um número inteiro.");
                scanner.nextLine();
            }
        }
    }

    private static Operacao lerOperacao(Scanner scanner) {
        while (true) {
            System.out.print("Escolha a operação (ADICIONAR, SUBTRAIR, MULTIPLICAR, DIVIDIR): ");
            String entrada = scanner.nextLine().trim().toUpperCase();
            try {
                return Operacao.valueOf(entrada);
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: operação inválida. Tente novamente.");
            }
        }
    }
}
