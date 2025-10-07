import java.util.LinkedList;

class Exercicio2 {
    
    private LinkedList<Integer>[] tabela;
    private int tamanho;

    public Exercicio2(int tamanho) {
        this.tamanho = tamanho;
        tabela = new LinkedList[tamanho];
        for (int i = 0; i < tamanho; i++) {
            tabela[i] = new LinkedList<>();
        }
    }

    private int funcaoHash(int codigo) {
        return codigo % tamanho;
    }

    public void inserir(int codigo) {
        int indice = funcaoHash(codigo);
        if (!tabela[indice].isEmpty()) {
            System.out.println("Colisão detectada para o código " + codigo + " na posição " + indice);
        }
        tabela[indice].add(codigo);
    }

    public void exibirTabela() {
        System.out.println("\nConteúdo da Tabela Hash:");
        for (int i = 0; i < tamanho; i++) {
            System.out.print("Posição " + i + ": ");
            if (tabela[i].isEmpty()) {
                System.out.println("Vazio");
            } else {
                System.out.println(tabela[i]);
            }
        }
    }

    public static void main(String[] args) {
        Exercicio2 batcaverna = new Exercicio2(10);
        int[] codigos = {7, 12, 22, 32};
        
        for (int codigo : codigos) {
            batcaverna.inserir(codigo);
        }
        batcaverna.exibirTabela();
    }
}