package Exercicios_Parte_4.Exercicio_2;

public abstract class FormaGeometrica {
    protected String nome;
    protected String cor;

    public FormaGeometrica(String nome, String cor) {
        this.nome = nome;
        this.cor = cor;
    }

    public abstract double calcularArea();
}
