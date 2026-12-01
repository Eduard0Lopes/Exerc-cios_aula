package Exercicios_Parte_5.Exercicio_5;

import java.util.LinkedList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LinkedList<Impressao> filaImpressao = new LinkedList<>();
        int opcao;

        do {
            System.out.println("\n=== FILA DE IMPRESSÃO ===");
            System.out.println("1 - Adicionar documento à fila");
            System.out.println("2 - Imprimir próximo documento");
            System.out.println("3 - Exibir fila de impressão");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Entrada inválida. Digite um número: ");
                scanner.next();
            }
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1:
                    adicionarDocumento(scanner, filaImpressao);
                    break;
                case 2:
                    imprimirProximo(filaImpressao);
                    break;
                case 3:
                    exibirFila(filaImpressao);
                    break;
                case 0:
                    System.out.println("Encerrando o sistema de impressão.");
                    break;
                default:
                    System.out.println("Opção inválida.");
                    break;
            }
        } while (opcao != 0);

        scanner.close();
    }

    private static void adicionarDocumento(Scanner scanner, LinkedList<Impressao> filaImpressao) {
        System.out.print("Nome do documento: ");
        String nome = scanner.nextLine().trim();

        int paginas;
        do {
            System.out.print("Número de páginas: ");
            while (!scanner.hasNextInt()) {
                System.out.print("Digite um número inteiro válido: ");
                scanner.next();
            }
            paginas = scanner.nextInt();
            scanner.nextLine();

            if (paginas <= 0) {
                System.out.println("O número de páginas deve ser maior que zero.");
            }
        } while (paginas <= 0);

        filaImpressao.addLast(new Impressao(nome, paginas));
        System.out.println("Documento adicionado ao final da fila.");
    }

    private static void imprimirProximo(LinkedList<Impressao> filaImpressao) {
        if (filaImpressao.isEmpty()) {
            System.out.println("A fila de impressão está vazia.");
            return;
        }

        Impressao atual = filaImpressao.removeFirst();
        System.out.println("Imprimindo: " + atual);
    }

    private static void exibirFila(LinkedList<Impressao> filaImpressao) {
        if (filaImpressao.isEmpty()) {
            System.out.println("Nenhum documento na fila de impressão.");
            return;
        }

        System.out.println("\n--- DOCUMENTOS NA FILA (FIFO) ---");
        int posicao = 1;
        for (Impressao doc : filaImpressao) {
            System.out.println(posicao + ". " + doc);
            posicao++;
        }
    }
}
