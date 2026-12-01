package Exercicios_Parte_1.Exercicio_7;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("------------------------------------------");
        System.out.println("-------------- Consorcio GC --------------");
        System.out.println("----------------- Regras -----------------");
        System.out.println("----------- 1. Maior de 18 anos ----------");
        System.out.println("----- 2. Salario maior do que R$2000 -----");
        System.out.println("------------------------------------------");

        System.out.print("\nDigite sua idade: " );
        int idade = sc.nextInt();
        System.out.print("Digite seu salario: ");
        double salario = sc.nextDouble();

        if (idade < 18 && salario < 2000 ) {
            System.out.println("NEGADO: Sua idade e seu salario sao incompativeis com as regras");
        } else if (idade > 18 && salario < 2000) {
            System.out.println("NEGADO: Sua idade esta aprovada porem seu salario é inferior as regras");
        } else if (idade < 18 && salario > 2000) {
            System.out.println("NEGADO: Seu salario condiz com as regras, porem sua idade nao");
        } else {
            System.out.println("APROVADO: Bem vindo!");
        }
        sc.close();
    }
}
