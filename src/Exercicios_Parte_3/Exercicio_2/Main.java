package Exercicios_Parte_3.Exercicio_2;

public class Main {
    public static void main(String[] args) {
        Circulo c1 = new Circulo(5.0);
        Circulo c2 = new Circulo(8.0, 2.0, 3.0);
        Circulo c3 = new Circulo(5.0, 2.0, 3.0);

        System.out.println(c1);
        System.out.printf("Área de c1: %.4f%n", c1.calcularArea());
        System.out.printf("Circunferência de c1: %.4f%n", c1.calcularCircunferencia());
        System.out.printf("Diâmetro de c1: %.4f%n", c1.calcularDiametro());

        System.out.println(c2);
        System.out.println("c1 e c3 têm o mesmo raio? " + c1.mesmoRaio(c3));
        System.out.println("c1.equals(c3)? " + c1.equals(c3));

        double areaSombreada = c2.calcularAreaSombreada(c3);
        System.out.printf("Área sombreada entre c2 e c3: %.4f%n", areaSombreada);

        c1.definirRaio(10.0);
        System.out.println("Após alterar raio de c1: " + c1);
    }
}
