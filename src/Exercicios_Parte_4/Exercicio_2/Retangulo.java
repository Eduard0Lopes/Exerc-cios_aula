package Exercicios_Parte_4.Exercicio_2;

public class Retangulo extends FormaGeometrica {
    private double largura;
    private double altura;

    public Retangulo(String cor, double largura, double altura) {
        super("Retângulo", cor);
        this.largura = largura;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return largura * altura;
    }
}
