package Exercicios_Parte_1.Exercicio_5;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("--- Calculadora de Segundos do Dia ---");
        System.out.print("Digite a hora (0-23): ");
        int hora = sc.nextInt();

        System.out.print("Digite o minuto (0-59): ");
        int minuto = sc.nextInt();

        System.out.print("Digite o segundo (0-59): ");
        int segundo = sc.nextInt();

        final int SEGUNDOS_EM_UM_MINUTO = 60;
        final int SEGUNDOS_EM_UMA_HORA = 3600;
        final int TOTAL_SEGUNDOS_DIA = 86400;

        int segundosPassados = (hora * SEGUNDOS_EM_UMA_HORA) +
                (minuto * SEGUNDOS_EM_UM_MINUTO) +
                segundo;

        int segundosFaltantes = TOTAL_SEGUNDOS_DIA - segundosPassados;

        System.out.println("\n--- Resultados ---");
        System.out.printf("Horário informado: %02d:%02d:%02d\n", hora, minuto, segundo);
        System.out.println("Segundos passados desde as 00h00: " + segundosPassados + " s");
        System.out.println("Segundos que faltam para a meia-noite: " + segundosFaltantes + " s");

        sc.close();
    }
}