package Exercicios_Parte_4.Exercicio_1;

public class Main {
    public static void main(String[] args) {
        Veiculo carro = new Carro("Toyota", "Corolla", 2023);
        Veiculo moto = new Moto("Honda", "CB 500", 2022);

        int distancia = 150;

        System.out.printf("Carro (%s %s): R$ %.2f%n", carro.marca, carro.modelo, carro.calcularCustoViagem(distancia));
        System.out.printf("Moto (%s %s): R$ %.2f%n", moto.marca, moto.modelo, moto.calcularCustoViagem(distancia));
    }
}
