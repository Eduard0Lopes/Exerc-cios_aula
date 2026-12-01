package Exercicios_Parte_6.Exercicio_1;

import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        Stack<Livro> pilhaLivros = new Stack<>();

        pilhaLivros.push(new Livro("Clean Code", "Programação"));
        pilhaLivros.push(new Livro("Dom Casmurro", "Literatura"));
        pilhaLivros.push(new Livro("Sapiens", "História"));
        pilhaLivros.push(new Livro("Padrões de Projeto", "Programação"));
        pilhaLivros.push(new Livro("1984", "Ficção"));

        imprimirPilha(pilhaLivros);
        imprimirPorCategoria(pilhaLivros, "Programação");
        esvaziarPilha(pilhaLivros);
    }

    private static void imprimirPilha(Stack<Livro> pilha) {
        System.out.println("\n--- ELEMENTOS NA PILHA (DO TOPO PARA A BASE) ---");
        if (pilha.isEmpty()) {
            System.out.println("A pilha está vazia.");
            return;
        }
        for (int i = pilha.size() - 1; i >= 0; i--) {
            System.out.println(pilha.get(i));
        }
    }

    private static void imprimirPorCategoria(Stack<Livro> pilha, String categoriaAlvo) {
        System.out.println("\n--- LIVROS DA CATEGORIA: " + categoriaAlvo + " ---");
        boolean encontrou = false;
        for (int i = pilha.size() - 1; i >= 0; i--) {
            Livro livro = pilha.get(i);
            if (livro.getCategoria().equalsIgnoreCase(categoriaAlvo)) {
                System.out.println(livro);
                encontrou = true;
            }
        }
        if (!encontrou) {
            System.out.println("Nenhum livro encontrado nessa categoria.");
        }
    }

    private static void esvaziarPilha(Stack<Livro> pilha) {
        System.out.println("\n--- REMOVENDO ELEMENTOS ATÉ ESVAZIAR (LIFO) ---");
        while (!pilha.isEmpty()) {
            Livro removido = pilha.pop();
            System.out.println("Removido do topo: " + removido);
        }
        System.out.println("Pilha vazia? " + pilha.isEmpty());
    }
}
