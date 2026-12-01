package Exercicios_Parte_4.Exercicio_2;

public class Quadrado extends FormaGeometrica {
    private double lado;

    public Quadrado(String cor, double lado) {
        super("Quadrado", cor);
        this.lado = lado;
    }

    @Override
    public double calcularArea() {
        return lado * lado;
    }
}
