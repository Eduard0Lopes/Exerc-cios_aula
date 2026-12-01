package Exercicios_Parte_1.Exercicio_2;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o primeiro numero: ");
        int n1 = sc.nextInt();
        System.out.print("Digite o segundo numero: ");
        int n2 = sc.nextInt();
        System.out.printf("O primeiro numero é %s e o segundo é %s", n1, n2);
        sc.close();
    }
}
