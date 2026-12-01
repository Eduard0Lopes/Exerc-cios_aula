package Exercicios_Parte_6.Exercicio_2;

import java.util.HashMap;
import java.util.Map;

public class Main {
    private static final int IDADE_TERCEIRA_IDADE = 60;

    public static void main(String[] args) {
        HashMap<String, Integer> idadesPorNome = new HashMap<>();

        idadesPorNome.put("Ana", 28);
        idadesPorNome.put("Carlos", 65);
        idadesPorNome.put("Beatriz", 42);
        idadesPorNome.put("José", 72);
        idadesPorNome.put("Marina", 60);

        imprimirIdadePorNome(idadesPorNome, "Carlos");
        imprimirIdadePorNome(idadesPorNome, "Lucas");

        imprimirTerceiraIdade(idadesPorNome);
    }

    private static void imprimirIdadePorNome(Map<String, Integer> mapa, String nome) {
        Integer idade = mapa.get(nome);
        if (idade != null) {
            System.out.println(nome + " tem " + idade + " anos.");
        } else {
            System.out.println("Nome \"" + nome + "\" não encontrado no mapa.");
        }
    }

    private static void imprimirTerceiraIdade(Map<String, Integer> mapa) {
        System.out.println("\n--- PESSOAS NA TERCEIRA IDADE (" + IDADE_TERCEIRA_IDADE + "+ ANOS) ---");
        boolean encontrou = false;
        for (Map.Entry<String, Integer> entrada : mapa.entrySet()) {
            if (entrada.getValue() != null && entrada.getValue() >= IDADE_TERCEIRA_IDADE) {
                System.out.println(entrada.getKey() + " (" + entrada.getValue() + " anos)");
                encontrou = true;
            }
        }
        if (!encontrou) {
            System.out.println("Nenhuma pessoa na terceira idade encontrada.");
        }
    }
}
