package Exercicios_Parte_7.Exercicio_5;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            int idade = lerIdade(scanner);
            validarIdade(idade);
            System.out.println("Idade válida: " + idade + " anos.");
        } catch (IdadeInvalidaException e) {
            System.out.println("Erro de validação: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }

    private static int lerIdade(Scanner scanner) {
        while (true) {
            System.out.print("Digite a sua idade: ");
            try {
                int idade = scanner.nextInt();
                scanner.nextLine();
                return idade;
            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida. Digite um número inteiro.");
                scanner.nextLine();
            }
        }
    }

    private static void validarIdade(int idade) {
        if (idade < 0 || idade > 150) {
            throw new IdadeInvalidaException("A idade deve estar entre 0 e 150 anos.");
        }
    }
}
