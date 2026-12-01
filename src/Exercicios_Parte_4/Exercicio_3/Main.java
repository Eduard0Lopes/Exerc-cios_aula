package Exercicios_Parte_4.Exercicio_3;

public class Main {
    public static void main(String[] args) {
        ContaCorrente cc = new ContaCorrente(1000.0);
        ContaPoupanca cp = new ContaPoupanca(2500.0);
        SeguroDeVida seguro = new SeguroDeVida();

        GerenciadorDeImpostoDeRenda gerenciador = new GerenciadorDeImpostoDeRenda();
        gerenciador.adicionar(cc);
        gerenciador.adicionar(cp);
        gerenciador.adicionar(seguro);

        System.out.printf("Tributo Conta Corrente: R$ %.2f%n", cc.calculaTributos());
        System.out.printf("Tributo Conta Poupança: R$ %.2f%n", cp.calculaTributos());
        System.out.printf("Tributo Seguro de Vida: R$ %.2f%n", seguro.calculaTributos());
        System.out.printf("Total de Imposto de Renda: R$ %.2f%n", gerenciador.getTotalTributos());
    }
}
