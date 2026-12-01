package Exercicios_Parte_2.Exercicio_1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite o início do intervalo: ");
        int inicio = scanner.nextInt();

        System.out.print("Digite o fim do intervalo: ");
        int fim = scanner.nextInt();

        System.out.println("Números primos entre " + inicio + " e " + fim + ":");

        for (int numero = inicio; numero <= fim; numero++) {

            boolean primo = true;

            if (numero < 2) {
                primo = false;
            }

            for (int divisor = 2; divisor < numero; divisor++) {
                if (numero % divisor == 0) {
                    primo = false;
                    break;
                }
            }

            if (primo) {
                System.out.println(numero);
            }
        }

        scanner.close();
    }
}

