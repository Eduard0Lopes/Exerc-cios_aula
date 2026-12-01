package Exercicios_Parte_5.Exercicio_6;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Reserva {
    private String nome;
    private String local;
    private String cpf;
    private LocalDate dataEntrada;
    private LocalDate dataSaida;

    public Reserva(String nome, String local, String cpf, LocalDate dataEntrada, LocalDate dataSaida) {
        this.nome = nome;
        this.local = local;
        this.cpf = cpf;
        this.dataEntrada = dataEntrada;
        this.dataSaida = dataSaida;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public LocalDate getDataEntrada() {
        return dataEntrada;
    }

    public void setDataEntrada(LocalDate dataEntrada) {
        this.dataEntrada = dataEntrada;
    }

    public LocalDate getDataSaida() {
        return dataSaida;
    }

    public void setDataSaida(LocalDate dataSaida) {
        this.dataSaida = dataSaida;
    }

    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        String entradaStr = dataEntrada != null ? dataEntrada.format(formatter) : "Sem data";
        String saidaStr = dataSaida != null ? dataSaida.format(formatter) : "Sem data";
        return String.format(
                "Passageiro: %s | CPF: %s | Destino: %s | Ida/Entrada: %s | Volta/Saída: %s",
                nome, cpf, local, entradaStr, saidaStr
        );
    }
}
