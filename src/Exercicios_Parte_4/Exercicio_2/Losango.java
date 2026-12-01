package Exercicios_Parte_4.Exercicio_2;

public class Losango extends FormaGeometrica {
    private double diagonalMaior;
    private double diagonalMenor;

    public Losango(String cor, double diagonalMaior, double diagonalMenor) {
        super("Losango", cor);
        this.diagonalMaior = diagonalMaior;
        this.diagonalMenor = diagonalMenor;
    }

    @Override
    public double calcularArea() {
        return (diagonalMaior * diagonalMenor) / 2.0;
    }
}
