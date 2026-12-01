package Exercicios_Parte_3.Exercicio_2;
import java.util.Locale;
import java.util.Objects;

public class Circulo {
    private double raio;
    private double x;
    private double y;

    public Circulo(double raio) {
        this(raio, 0.0, 0.0);
    }

    public Circulo(double raio, double x, double y) {
        validarRaioPositivo(raio);
        this.raio = raio;
        this.x = x;
        this.y = y;
    }

    private void validarRaioPositivo(double valorRaio) {
        if (Double.isNaN(valorRaio) || Double.isInfinite(valorRaio) || valorRaio <= 0) {
            throw new IllegalArgumentException("O raio deve ser um valor positivo.");
        }
    }

    public double getRaio() {
        return raio;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public void definirRaio(double novoRaio) {
        validarRaioPositivo(novoRaio);
        this.raio = novoRaio;
    }

    public double calcularArea() {
        validarRaioPositivo(this.raio);
        return Math.PI * this.raio * this.raio;
    }

    public double calcularCircunferencia() {
        validarRaioPositivo(this.raio);
        return 2.0 * Math.PI * this.raio;
    }

    public double calcularDiametro() {
        validarRaioPositivo(this.raio);
        return 2.0 * this.raio;
    }

    public double calcularAreaSombreada(Circulo outro) {
        Objects.requireNonNull(outro, "O outro círculo não pode ser nulo.");
        validarRaioPositivo(this.raio);
        validarRaioPositivo(outro.raio);
        if (Double.compare(this.x, outro.x) != 0 || Double.compare(this.y, outro.y) != 0) {
            throw new IllegalArgumentException("Os círculos devem ser concêntricos (mesmo centro x, y).");
        }
        if (Double.compare(this.raio, outro.raio) == 0) {
            throw new IllegalArgumentException("Os círculos concêntricos devem ter raios diferentes.");
        }
        double maiorArea = Math.max(this.calcularArea(), outro.calcularArea());
        double menorArea = Math.min(this.calcularArea(), outro.calcularArea());
        return maiorArea - menorArea;
    }

    public boolean mesmoRaio(Circulo outro) {
        if (outro == null) {
            return false;
        }
        return Double.compare(this.raio, outro.raio) == 0;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Circulo)) {
            return false;
        }
        Circulo circulo = (Circulo) o;
        return Double.compare(circulo.raio, raio) == 0;
    }

    @Override
    public int hashCode() {
        return Double.hashCode(raio);
    }

    @Override
    public String toString() {
        return String.format(
                Locale.US,
                "Circulo[centro=(%.2f, %.2f), raio=%.2f, diametro=%.2f, area=%.4f, circunferencia=%.4f]",
                x, y, raio, calcularDiametro(), calcularArea(), calcularCircunferencia()
        );
    }
}
