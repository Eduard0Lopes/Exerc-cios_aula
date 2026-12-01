package Exercicios_Parte_6.Exercicio_4;

import java.util.LinkedHashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        LinkedHashMap<String, Double> produtos = new LinkedHashMap<>();

        produtos.put("Arroz 5kg", 24.90);
        produtos.put("Feijão Preto 1kg", 8.50);
        produtos.put("Leite Integral 1L", 4.79);
        produtos.put("Café Torrado 500g", 18.20);
        produtos.put("Açúcar Refinado 1kg", 4.30);

        for (Map.Entry<String, Double> entry : produtos.entrySet()) {
            System.out.printf("%s - R$ %.2f%n", entry.getKey(), entry.getValue());
        }
    }
}
