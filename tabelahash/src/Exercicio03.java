import java.util.LinkedList;
import java.util.Random;

class Exercicio3 {

    private LinkedList<Integer>[] tabela;
    private int tamanho;
    private int colisoes;

    public Exercicio3(int tamanho) {
        this.tamanho = tamanho;
        tabela = new LinkedList[tamanho];
        for (int i = 0; i < tamanho; i++) {
            tabela[i] = new LinkedList<>();
        }
        this.colisoes = 0;
    }

    private int funcaoHash(int numero) {
        return numero % tamanho;
    }

    public void inserir(int numero) {
        int indice = funcaoHash(numero);
        if (!tabela[indice].isEmpty()) {
            colisoes++;
        }
        tabela[indice].add(numero);
    }

    public int getColisoes() {
        return colisoes;
    }

    public static void main(String[] args) {
        Exercicio3 hashFlash = new Exercicio3(11);
        Random random = new Random();
        
        System.out.println("Inserindo 20 números aleatórios...");
        for (int i = 0; i < 20; i++) {
            int numeroAleatorio = random.nextInt(100); 
            hashFlash.inserir(numeroAleatorio);
        }
        
        System.out.println("Total de colisões: " + hashFlash.getColisoes());
    }
}