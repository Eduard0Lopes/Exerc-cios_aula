package Exercicios_Parte_5.Exercicio_2;

import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[10];

        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = random.nextInt(100) + 1;
        }

        System.out.print("Digite um número entre 1 e 100 para buscar: ");
        int alvo = scanner.nextInt();

        boolean encontrado = false;
        int indiceEncontrado = -1;

        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == alvo) {
                encontrado = true;
                indiceEncontrado = i;
                break;
            }
        }

        if (encontrado) {
            System.out.println("O número " + alvo + " foi encontrado no array (posição " + indiceEncontrado + ").");
        } else {
            System.out.println("O número " + alvo + " NÃO foi encontrado no array.");
        }

        System.out.print("Array gerado: ");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print(numeros[i] + (i < numeros.length - 1 ? ", " : "\n"));
        }

        scanner.close();
    }
}
