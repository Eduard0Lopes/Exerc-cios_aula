package Exercicios_Parte_2.Exercicio_2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        String continuar = "s";

        while (!continuar.equalsIgnoreCase("n")) {

            System.out.print("Digite o primeiro número: ");
            double numero1 = scanner.nextDouble();

            System.out.print("Digite o segundo número: ");
            double numero2 = scanner.nextDouble();

            System.out.println("\nEscolha a operação:");
            System.out.println("1 - Adição (+)");
            System.out.println("2 - Subtração (-)");
            System.out.println("3 - Multiplicação (*)");
            System.out.println("4 - Divisão (/)");

            System.out.print("Operação: ");
            int operacao = scanner.nextInt();

            switch (operacao) {

                case 1:
                    System.out.println("Resultado: " + (numero1 + numero2));
                    break;

                case 2:
                    System.out.println("Resultado: " + (numero1 - numero2));
                    break;

                case 3:
                    System.out.println("Resultado: " + (numero1 * numero2));
                    break;

                case 4:
                    if (numero2 != 0) {
                        System.out.println("Resultado: " + (numero1 / numero2));
                    } else {
                        System.out.println("Erro: divisão por zero!");
                    }
                    break;

                default:
                    System.out.println("Operação inválida!");
            }

            System.out.print("\nDeseja realizar outra operação? (s/n): ");
            continuar = scanner.next();

            System.out.println();
        }

        System.out.println("Calculadora encerrada!");

        scanner.close();
    }
}

