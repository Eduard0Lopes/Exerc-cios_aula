package Exercicios_Parte_7.Exercicio_1;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Desenhavel> figuras = List.of(new Circulo(), new Quadrado());

        for (Desenhavel figura : figuras) {
            figura.desenhar();
        }
    }
}
