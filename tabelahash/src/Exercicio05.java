class Exercicio5 {
    
    private Integer[] tabela;
    private int tamanho;

    public Exercicio5(int tamanho) {
        this.tamanho = tamanho;
        tabela = new Integer[tamanho];
    }

    private int funcaoHash(int numeroSerie) {
        return numeroSerie % tamanho;
    }

    public void inserir(int numeroSerie) {
        int indice = funcaoHash(numeroSerie);
        if (tabela[indice] == null) {
            tabela[indice] = numeroSerie;
            System.out.println("Número de série " + numeroSerie + " inserido na posição " + indice);
        } else {
            System.out.println("Falha na inserção: a posição " + indice + " já está ocupada pelo número de série " + tabela[indice] + ". O número " + numeroSerie + " não pôde ser inserido.");
        }
    }

    public static void main(String[] args) {
        Exercicio5 hashHomemFerro = new Exercicio5(10);
        int[] numerosSerie = {12, 22, 32, 42, 53, 64, 75, 86};
        
        for (int numero : numerosSerie) {
            hashHomemFerro.inserir(numero);
        }
    }
}