package Exercicios_Parte_1.Exercicio_1;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite seu nome: ");
        String nome = sc.nextLine();
        System.out.printf("Seu nome é: %s", nome);
        sc.close();
    }
}
