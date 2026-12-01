package Exercicios_Parte_4.Exercicio_2;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<FormaGeometrica> formas = new ArrayList<>();

        formas.add(new Retangulo("Azul", 6.0, 4.0));
        formas.add(new Circulo("Vermelho", 3.0));
        formas.add(new Triangulo("Verde", 5.0, 8.0));
        formas.add(new Quadrado("Amarelo", 4.5));
        formas.add(new Losango("Roxo", 10.0, 6.0));

        for (FormaGeometrica forma : formas) {
            System.out.printf("%s (%s) - Área: %.2f%n", forma.nome, forma.cor, forma.calcularArea());
        }
    }
}
