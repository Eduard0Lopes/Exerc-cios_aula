package Exercicios_Parte_4.Exercicio_3;

public class GerenciadorDeImpostoDeRenda {
    private double totalTributos;

    public void adicionar(Tributavel t) {
        if (t != null) {
            totalTributos += t.calculaTributos();
        }
    }

    public double getTotalTributos() {
        return totalTributos;
    }
}
