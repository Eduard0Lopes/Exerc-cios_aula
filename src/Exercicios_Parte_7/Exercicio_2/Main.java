package Exercicios_Parte_7.Exercicio_2;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite um dia da semana (SEGUNDA, TERCA, QUARTA, QUINTA, SEXTA, SABADO, DOMINGO): ");
        String entrada = scanner.nextLine().trim().toUpperCase();

        try {
            DiaDaSemana dia = DiaDaSemana.valueOf(entrada);
            imprimirMensagem(dia);
        } catch (IllegalArgumentException e) {
            System.out.println("Dia da semana inválido.");
        }

        scanner.close();
    }

    private static void imprimirMensagem(DiaDaSemana dia) {
        switch (dia) {
            case SEGUNDA:
                System.out.println("Início da semana, foco total!");
                break;
            case TERCA:
                System.out.println("Terça-feira firme nos estudos e tarefas.");
                break;
            case QUARTA:
                System.out.println("Metade da semana concluída.");
                break;
            case QUINTA:
                System.out.println("Quase chegando ao fim de semana.");
                break;
            case SEXTA:
                System.out.println("Sextou! Reta final da semana.");
                break;
            case SABADO:
                System.out.println("Sábado para descansar ou colocar projetos em dia.");
                break;
            case DOMINGO:
                System.out.println("Domingo de descanso e preparação para a semana.");
                break;
        }
    }
}
