package Exercicios_Parte_4.Exercicio_3;

public class SeguroDeVida implements Tributavel {
    private static final double TAXA_FIXA = 42.0;

    @Override
    public double calculaTributos() {
        return TAXA_FIXA;
    }
}
