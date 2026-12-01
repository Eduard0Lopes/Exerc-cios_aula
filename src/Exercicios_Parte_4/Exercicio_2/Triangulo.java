package Exercicios_Parte_4.Exercicio_2;

public class Triangulo extends FormaGeometrica {
    private double base;
    private double altura;

    public Triangulo(String cor, double base, double altura) {
        super("Triângulo", cor);
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return (base * altura) / 2.0;
    }
}
