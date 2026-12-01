package Exercicios_Parte_7.Exercicio_3_e_4;

public class Calculadora implements Calculavel {
    @Override
    public int adicionar(int a, int b) {
        return a + b;
    }

    @Override
    public int subtrair(int a, int b) {
        return a - b;
    }

    @Override
    public int multiplicar(int a, int b) {
        return a * b;
    }

    @Override
    public int dividir(int a, int b) {
        if (b == 0) {
            throw new ArithmeticException("Divisão por zero não é permitida.");
        }
        return a / b;
    }

    public int calcular(Operacao operacao, int a, int b) {
        if (operacao == null) {
            throw new IllegalArgumentException("Operação inválida.");
        }
        return switch (operacao) {
            case ADICIONAR -> adicionar(a, b);
            case SUBTRAIR -> subtrair(a, b);
            case MULTIPLICAR -> multiplicar(a, b);
            case DIVIDIR -> dividir(a, b);
        };
    }
}
