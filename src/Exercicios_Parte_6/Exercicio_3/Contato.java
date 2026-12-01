package Exercicios_Parte_6.Exercicio_3;

public class Contato {
    private String nome;
    private String telefone;
    private String endereco;
    private String localCidade;

    public Contato(String nome, String telefone, String endereco, String localCidade) {
        this.nome = nome;
        this.telefone = telefone;
        this.endereco = endereco;
        this.localCidade = localCidade;
    }

    public String getNome() {
        return nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public String getEndereco() {
        return endereco;
    }

    public String getLocalCidade() {
        return localCidade;
    }

    @Override
    public String toString() {
        return String.format("%s | Tel: %s | End: %s | Região: %s", nome, telefone, endereco, localCidade);
    }
}
