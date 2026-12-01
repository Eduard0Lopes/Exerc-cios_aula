package Exercicios_Parte_2.Exercicio_5;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int numeroSecreto = 300000;
        int palpite;

        System.out.println("Leônidas: Quantos inimigos iremos enfrentar?");

        do {
            System.out.print("Digite seu palpite: ");
            palpite = scanner.nextInt();

            if (palpite < numeroSecreto) {
                System.out.println("Um pouco mais!");
            } else if (palpite > numeroSecreto) {
                System.out.println("Um pouco menos!");
            } else {
                System.out.println("Acertou! Esta é a quantidade de inimigos!");
            }

        } while (palpite != numeroSecreto);

        scanner.close();
    }
}

