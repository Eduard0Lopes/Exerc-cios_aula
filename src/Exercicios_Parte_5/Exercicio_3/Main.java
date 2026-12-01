package Exercicios_Parte_5.Exercicio_3;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Tarefa> tarefas = new ArrayList<>();
        int opcao;

        do {
            System.out.println("\n=== GERENCIADOR DE TAREFAS ===");
            System.out.println("1 - Adicionar tarefa");
            System.out.println("2 - Remover tarefa");
            System.out.println("3 - Exibir todas as tarefas");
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
                    adicionarTarefa(scanner, tarefas);
                    break;
                case 2:
                    removerTarefa(scanner, tarefas);
                    break;
                case 3:
                    exibirTarefas(tarefas);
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

    private static void adicionarTarefa(Scanner scanner, ArrayList<Tarefa> tarefas) {
        System.out.print("Título: ");
        String titulo = scanner.nextLine().trim();

        LocalDate data = lerData(scanner);

        System.out.print("Descrição: ");
        String descricao = scanner.nextLine().trim();

        tarefas.add(new Tarefa(titulo, data, descricao));
        System.out.println("Tarefa adicionada com sucesso.");
    }

    private static LocalDate lerData(Scanner scanner) {
        while (true) {
            System.out.print("Data (dd/MM/yyyy): ");
            String textoData = scanner.nextLine().trim();
            try {
                return LocalDate.parse(textoData, FORMATO_DATA);
            } catch (DateTimeParseException e) {
                System.out.println("Formato de data inválido. Use dd/MM/yyyy.");
            }
        }
    }

    private static void removerTarefa(Scanner scanner, ArrayList<Tarefa> tarefas) {
        if (tarefas.isEmpty()) {
            System.out.println("A lista de tarefas está vazia.");
            return;
        }

        exibirTarefas(tarefas);
        System.out.print("Digite o número da tarefa para remover: ");

        while (!scanner.hasNextInt()) {
            System.out.print("Digite um número válido: ");
            scanner.next();
        }
        int indice = scanner.nextInt();
        scanner.nextLine();

        if (indice < 1 || indice > tarefas.size()) {
            System.out.println("Índice fora do intervalo.");
            return;
        }

        Tarefa removida = tarefas.remove(indice - 1);
        System.out.println("Tarefa removida: " + removida.getTitulo());
    }

    private static void exibirTarefas(ArrayList<Tarefa> tarefas) {
        if (tarefas.isEmpty()) {
            System.out.println("Nenhuma tarefa cadastrada.");
            return;
        }

        System.out.println("\n--- LISTA DE TAREFAS ---");
        for (int i = 0; i < tarefas.size(); i++) {
            System.out.println((i + 1) + ". " + tarefas.get(i));
        }
    }
}
