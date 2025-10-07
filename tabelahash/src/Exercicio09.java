import java.util.LinkedList;

class Exercicio9 {
    
    private LinkedList<String>[] tabela;
    private int tamanho;

    public Exercicio9(int tamanho) {
        this.tamanho = tamanho;
        tabela = new LinkedList[tamanho];
        for (int i = 0; i < tamanho; i++) {
            tabela[i] = new LinkedList<>();
        }
    }

    private int funcaoHash(String palavra) {
        int somaAscii = 0;
        for (char c : palavra.toCharArray()) {
            somaAscii += c;
        }
        return somaAscii % tamanho;
    }

    public void inserir(String palavra) {
        int indice = funcaoHash(palavra);
        tabela[indice].add(palavra);
        System.out.println("A palavra '" + palavra + "' foi armazenada na posição " + indice);
    }

    public static void main(String[] args) {
        Exercicio9 hashHeroiQuestao = new Exercicio9(11);
        String[] palavras = {"oraculo", "sombra", "codigo", "iluminatti", "agenda"};
        
        for (String palavra : palavras) {
            hashHeroiQuestao.inserir(palavra);
        }
    }
}