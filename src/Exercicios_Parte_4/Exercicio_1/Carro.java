package Exercicios_Parte_4.Exercicio_1;

public class Carro extends Veiculo {
    private static final double CUSTO_POR_KM = 0.20;

    public Carro(String marca, String modelo, int ano) {
        super(marca, modelo, ano);
    }

    @Override
    public double calcularCustoViagem(int distancia) {
        if (distancia < 0) {
            throw new IllegalArgumentException("A distância não pode ser negativa.");
        }
        return distancia * CUSTO_POR_KM;
    }
}
