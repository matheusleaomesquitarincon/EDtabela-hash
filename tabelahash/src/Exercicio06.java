import java.util.LinkedList;

class Exercicio6 {
    
    private LinkedList<Integer>[] tabela;
    private int tamanho;

    public Exercicio6(int tamanho) {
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
        tabela[indice].add(codigo);
    }

    public void mostrarConteudo() {
        System.out.println("Conteúdo da Tabela Hash (Flechas):");
        for (int i = 0; i < tamanho; i++) {
            System.out.print("Lista " + i + ": ");
            if (tabela[i].isEmpty()) {
                System.out.println("Vazio");
            } else {
                System.out.println(tabela[i]);
            }
        }
    }

    public static void main(String[] args) {
        Exercicio6 hashArqueiroVerde = new Exercicio6(5);
        int[] codigos = {10, 15, 20, 25, 30};
        
        for (int codigo : codigos) {
            hashArqueiroVerde.inserir(codigo);
        }
        
        hashArqueiroVerde.mostrarConteudo();
    }
}