import java.util.LinkedList;

class Exercicio4 {
    
    private LinkedList<String>[] tabela;
    private int tamanho;

    public Exercicio4(int tamanho) {
        this.tamanho = tamanho;
        tabela = new LinkedList[tamanho];
        for (int i = 0; i < tamanho; i++) {
            tabela[i] = new LinkedList<>();
        }
    }

    private int funcaoHash(String nome) {
        int somaAscii = 0;
        for (char c : nome.toCharArray()) {
            somaAscii += c;
        }
        return somaAscii % tamanho;
    }

    public void inserir(String nome) {
        int indice = funcaoHash(nome);
        tabela[indice].add(nome);
        System.out.println("O inimigo '" + nome + "' foi inserido no índice " + indice);
    }

    public static void main(String[] args) {
        Exercicio4 hashMulherMaravilha = new Exercicio4(7);
        String[] inimigos = {"Ares", "Cheetah", "Circe"};
        
        for (String inimigo : inimigos) {
            hashMulherMaravilha.inserir(inimigo);
        }
    }
}