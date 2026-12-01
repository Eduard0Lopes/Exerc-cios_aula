package Exercicios_Parte_6.Exercicio_3;

import java.util.Map;
import java.util.TreeMap;

public class Main {
    public static void main(String[] args) {
        TreeMap<String, Contato> agenda = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);

        adicionarContato(agenda, new Contato("Mariana Costa", "(51) 99100-1122", "Rua das Flores, 120", "Sul"));
        adicionarContato(agenda, new Contato("André Silva", "(51) 99200-3344", "Av. Central, 450", "Centro"));
        adicionarContato(agenda, new Contato("Beatriz Souza", "(51) 99300-5566", "Rua Norte, 89", "Norte"));
        adicionarContato(agenda, new Contato("Lucas Pereira", "(51) 99400-7788", "Rua Leste, 310", "Leste"));
        adicionarContato(agenda, new Contato("Carla Mendes", "(51) 99500-9900", "Av. Oeste, 75", "Oeste"));
        adicionarContato(agenda, new Contato("Fernando Lima", "(51) 99600-2211", "Rua Guaíba, 540", "Sul"));

        imprimirOrdemAlfabetica(agenda);
        imprimirPorLocalidade(agenda, "Sul");
        imprimirPorLocalidade(agenda, "Oeste");
    }

    private static void adicionarContato(Map<String, Contato> agenda, Contato contato) {
        if (contato != null && contato.getNome() != null) {
            agenda.put(contato.getNome(), contato);
        }
    }

    private static void imprimirOrdemAlfabetica(Map<String, Contato> agenda) {
        System.out.println("--- AGENDA EM ORDEM ALFABÉTICA ---");
        if (agenda.isEmpty()) {
            System.out.println("Agenda vazia.");
            return;
        }
        for (Contato contato : agenda.values()) {
            System.out.println(contato);
        }
    }

    private static void imprimirPorLocalidade(Map<String, Contato> agenda, String localidade) {
        System.out.println("\n--- CONTATOS DA REGIÃO: " + localidade + " ---");
        boolean encontrou = false;
        for (Contato contato : agenda.values()) {
            if (contato.getLocalCidade() != null && contato.getLocalCidade().equalsIgnoreCase(localidade)) {
                System.out.println(contato);
                encontrou = true;
            }
        }
        if (!encontrou) {
            System.out.println("Nenhum contato encontrado para a localidade " + localidade + ".");
        }
    }
}
