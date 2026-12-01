package Exercicios_Parte_5.Exercicio_4;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Compra> listaCompras = new ArrayList<>();
        int opcao;

        do {
            System.out.println("\n=== LISTA DE COMPRAS ===");
            System.out.println("1 - Adicionar item");
            System.out.println("2 - Remover item");
            System.out.println("3 - Exibir lista de compras");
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
                    adicionarItem(scanner, listaCompras);
                    break;
                case 2:
                    removerItem(scanner, listaCompras);
                    break;
                case 3:
                    exibirLista(listaCompras);
                    break;
                case 0:
                    System.out.println("Encerrando o programa.");
                    break;
                default:
                    System.out.println("Opção inválida.");
                    break;
            }
        } while (opcao != 0);

        scanner.close();
    }

    private static void adicionarItem(Scanner scanner, ArrayList<Compra> listaCompras) {
        System.out.print("Nome do item: ");
        String nome = scanner.nextLine().trim();

        LocalDate validade = lerDataValidade(scanner);

        listaCompras.add(new Compra(nome, validade));
        System.out.println("Item adicionado à lista de compras.");
    }

    private static LocalDate lerDataValidade(Scanner scanner) {
        while (true) {
            System.out.print("Data de validade (dd/MM/yyyy): ");
            String textoData = scanner.nextLine().trim();
            try {
                return LocalDate.parse(textoData, FORMATO_DATA);
            } catch (DateTimeParseException e) {
                System.out.println("Data inválida. Use o formato dd/MM/yyyy.");
            }
        }
    }

    private static void removerItem(Scanner scanner, ArrayList<Compra> listaCompras) {
        if (listaCompras.isEmpty()) {
            System.out.println("A lista de compras está vazia.");
            return;
        }

        exibirLista(listaCompras);
        System.out.print("Digite o número do item para remover: ");

        while (!scanner.hasNextInt()) {
            System.out.print("Digite um número válido: ");
            scanner.next();
        }
        int indice = scanner.nextInt();
        scanner.nextLine();

        if (indice < 1 || indice > listaCompras.size()) {
            System.out.println("Número fora do intervalo da lista.");
            return;
        }

        Compra removido = listaCompras.remove(indice - 1);
        System.out.println("Item removido: " + removido.getNome());
    }

    private static void exibirLista(ArrayList<Compra> listaCompras) {
        if (listaCompras.isEmpty()) {
            System.out.println("Nenhum item na lista de compras.");
            return;
        }

        System.out.println("\n--- ITENS NA LISTA DE COMPRAS ---");
        for (int i = 0; i < listaCompras.size(); i++) {
            System.out.println((i + 1) + ". " + listaCompras.get(i));
        }
    }
}
