package Exercicios_Parte_2.Exercicio_3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite uma palavra ou frase: ");
        String texto = scanner.nextLine();

        int metade = texto.length() / 2;

        String primeiraParte = texto.substring(0, metade);

        System.out.println("Primeira metade: " + primeiraParte);

        scanner.close();
    }
}

