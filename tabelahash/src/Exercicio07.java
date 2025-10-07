import java.util.LinkedList;

class Exercicio7 {

    private LinkedList<Integer>[] tabela;
    private int tamanho;

    public Exercicio7(int tamanho) {
        this.tamanho = tamanho;
        tabela = new LinkedList[tamanho];
        for (int i = 0; i < tamanho; i++) {
            tabela[i] = new LinkedList<>();
        }
    }

    private int funcaoHash(int numero) {
        return numero % tamanho;
    }

    public void inserir(int numero) {
        int indice = funcaoHash(numero);
        tabela[indice].add(numero);
    }

    public void mostrarIndices() {
        System.out.println("Índices e conteúdo da Tabela Hash (Cidades Salvas):");
        for (int i = 0; i < tamanho; i++) {
            System.out.print("Índice " + i + ": ");
            if (tabela[i].isEmpty()) {
                System.out.println("Vazio");
            } else {
                System.out.println(tabela[i]);
            }
        }
    }

    public static void main(String[] args) {
        Exercicio7 hashSuperman = new Exercicio7(5);
        int[] numeros = {12, 17, 22, 2, 7, 3, 8};
        
        for (int num : numeros) {
            hashSuperman.inserir(num);
        }
        
        hashSuperman.mostrarIndices();
    }
}