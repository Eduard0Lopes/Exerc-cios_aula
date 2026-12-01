package Exercicios_Parte_1.Exercicio_6;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite sua idade: ");
        int idade = sc.nextInt();

        if(idade >= 18 && idade <= 64) {
            System.out.println("Voto obrigatorio.");
        } else if (idade == 16 || idade == 17 || idade >= 65) {
            System.out.println("Seu voto é facultativo");
        } else {
            System.out.println("Voce nao pode votar.");
        }

        sc.close();
    }
}
