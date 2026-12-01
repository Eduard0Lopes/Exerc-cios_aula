package Exercicios_Parte_1.Exercicio_3;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o primeiro numero: ");
        int n1 = sc.nextInt();
        System.out.print("Digite o segundo numero: ");
        int n2 = sc.nextInt();
        System.out.print("Digite o terceiro numero: ");
        int n3 = sc.nextInt();

        int maior = Math.max(n1, Math.max(n2, n3));
        int menor = Math.min(n1, Math.min(n2, n3));

        double media = (double) (n1 + n2 + n3) / 3;

        if (maior == menor){
            System.out.println("--- Resultados ---");
            System.out.println("Os 3 valores inseridos sao iguais.");
            System.out.println("Media: " + media);
        } else {
            System.out.println("--- Resultados ---");
            System.out.println("Maior numero: " + maior);
            System.out.println("Menor numero: " + menor);
            System.out.println("Media: " + media);
        }


        sc.close();
    }
}
