package Exercicios_Parte_5.Exercicio_6;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.LinkedList;
import java.util.Scanner;

public class Main {
    private static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LinkedList<Reserva> reservas = new LinkedList<>();
        int opcao;

        do {
            System.out.println("\n=== SISTEMA DE RESERVAS DE PASSAGENS ===");
            System.out.println("1 - Reservar passagem");
            System.out.println("2 - Cancelar reserva");
            System.out.println("3 - Exibir reservas");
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
                    reservarPassagem(scanner, reservas);
                    break;
                case 2:
                    cancelarReserva(scanner, reservas);
                    break;
                case 3:
                    exibirReservas(reservas);
                    break;
                case 0:
                    System.out.println("Encerrando o sistema de reservas.");
                    break;
                default:
                    System.out.println("Opção inválida.");
                    break;
            }
        } while (opcao != 0);

        scanner.close();
    }

    private static void reservarPassagem(Scanner scanner, LinkedList<Reserva> reservas) {
        System.out.print("Nome do passageiro: ");
        String nome = scanner.nextLine().trim();

        System.out.print("Local / Destino: ");
        String local = scanner.nextLine().trim();

        System.out.print("CPF: ");
        String cpf = scanner.nextLine().trim();

        LocalDate dataEntrada = lerData(scanner, "Data de entrada (dd/MM/yyyy): ");
        LocalDate dataSaida = lerDataSaidaValida(scanner, dataEntrada);

        reservas.add(new Reserva(nome, local, cpf, dataEntrada, dataSaida));
        System.out.println("Reserva realizada com sucesso.");
    }

    private static LocalDate lerData(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            String textoData = scanner.nextLine().trim();
            try {
                return LocalDate.parse(textoData, FORMATO_DATA);
            } catch (DateTimeParseException e) {
                System.out.println("Data inválida. Use o formato dd/MM/yyyy.");
            }
        }
    }

    private static LocalDate lerDataSaidaValida(Scanner scanner, LocalDate dataEntrada) {
        while (true) {
            LocalDate dataSaida = lerData(scanner, "Data de saída (dd/MM/yyyy): ");
            if (dataSaida.isBefore(dataEntrada)) {
                System.out.println("A data de saída não pode ser anterior à data de entrada.");
            } else {
                return dataSaida;
            }
        }
    }

    private static void cancelarReserva(Scanner scanner, LinkedList<Reserva> reservas) {
        if (reservas.isEmpty()) {
            System.out.println("Não há reservas cadastradas.");
            return;
        }

        exibirReservas(reservas);
        System.out.print("Digite o número da reserva para cancelar: ");

        while (!scanner.hasNextInt()) {
            System.out.print("Digite um número válido: ");
            scanner.next();
        }
        int indice = scanner.nextInt();
        scanner.nextLine();

        if (indice < 1 || indice > reservas.size()) {
            System.out.println("Número de reserva inválido.");
            return;
        }

        Reserva cancelada = reservas.remove(indice - 1);
        System.out.println("Reserva cancelada para: " + cancelada.getNome() + " (" + cancelada.getLocal() + ")");
    }

    private static void exibirReservas(LinkedList<Reserva> reservas) {
        if (reservas.isEmpty()) {
            System.out.println("Nenhuma reserva encontrada.");
            return;
        }

        System.out.println("\n--- LISTA DE RESERVAS ---");
        for (int i = 0; i < reservas.size(); i++) {
            System.out.println((i + 1) + ". " + reservas.get(i));
        }
    }
}
