package Exercicios_Parte_1.Exercicio_8;

import java.util.Scanner;

// Criar um algoritmo para definir as filas prioritárias.
// Seu programa deve exibir um menu de opções, perguntando se a pessoa é Gestante, Idosa ou PCD.
// Se ela for PCD, Idosa ou Gestante, tem direito à fila. Se não, não tem direito. Prioritária.
public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);

        boolean prioridade;

        System.out.println("Digite o numero se voce se encaixa em algum desses grupos abaixo?");
        System.out.println("1. PCD");
        System.out.println("2. Gestante");
        System.out.println("3. Idosa");
        System.out.println("4. Nenhum dos anteriores");
        System.out.print("Digite seu grupo: ");
        int escolha = sc.nextInt();
        switch (escolha) {
            case 1, 2, 3: prioridade = true;
                if (prioridade) {
                    System.out.println("Voce se encaixa na fila de prioridade");
                }
            break;

            case 4: prioridade = false;
            if (!prioridade) {
                System.out.println("Voce nao se encaixa na fila de prioridade");
            }
            break;

            default:
                System.out.println("Opcao invalida.");
                break;
        }
    }
}
