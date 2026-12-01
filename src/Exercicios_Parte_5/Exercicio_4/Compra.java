package Exercicios_Parte_5.Exercicio_4;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Compra {
    private String nome;
    private LocalDate dataValidade;

    public Compra(String nome, LocalDate dataValidade) {
        this.nome = nome;
        this.dataValidade = dataValidade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getDataValidade() {
        return dataValidade;
    }

    public void setDataValidade(LocalDate dataValidade) {
        this.dataValidade = dataValidade;
    }

    public boolean estaVencido(LocalDate referencia) {
        return dataValidade != null && referencia != null && dataValidade.isBefore(referencia);
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String validadeFormatada = dataValidade != null ? dataValidade.format(formatter) : "Sem validade";
        return String.format("%s (Validade: %s)", nome, validadeFormatada);
    }
}
