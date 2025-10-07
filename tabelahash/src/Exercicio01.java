import java.util.LinkedList;

class Exercicio1 {

    static class Par {
        int id;
        double peso;

        Par(int id, double peso) {
            this.id = id;
            this.peso = peso;
        }

        @Override
        public String toString() {
            return "ID: " + id + ", Peso: " + peso;
        }
    }

    private LinkedList<Par>[] tabela;
    private int tamanho;

    public Exercicio1(int tamanho) {
        this.tamanho = tamanho;
        tabela = new LinkedList[tamanho];
        for (int i = 0; i < tamanho; i++) {
            tabela[i] = new LinkedList<>();
        }
    }

    private int funcaoHash(int id) {
        return id % tamanho;
    }

    public void inserir(int id, double peso) {
        int indice = funcaoHash(id);
        tabela[indice].add(new Par(id, peso));
        System.out.println("Peça com ID " + id + " e peso " + peso + " armazenada na posição " + indice);
    }

    public static void main(String[] args) {
        Exercicio1 hashLexLuthor = new Exercicio1(10); 
        hashLexLuthor.inserir(1, 15.5);
        hashLexLuthor.inserir(5, 22.1);
        hashLexLuthor.inserir(12, 8.9);
        hashLexLuthor.inserir(15, 30.0);
        hashLexLuthor.inserir(21, 10.2);
    }
}