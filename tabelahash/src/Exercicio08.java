import java.util.HashSet;
import java.util.Scanner;

class Exercicio8 {
    public static void main(String[] args) {
        
        HashSet<Integer> missoesConcluidas = new HashSet<>();
        Scanner scanner = new Scanner(System.in);
        
        missoesConcluidas.add(101);
        missoesConcluidas.add(205);
        missoesConcluidas.add(310);
        missoesConcluidas.add(450);
        missoesConcluidas.add(520);
        
        System.out.print("Digite um número de missão para verificar: ");
        int numeroMissao = scanner.nextInt();
        
        if (missoesConcluidas.contains(numeroMissao)) {
            System.out.println("A missão " + numeroMissao + " já foi concluída.");
        } else {
            System.out.println("A missão " + numeroMissao + " ainda não foi concluída.");
        }
        
        scanner.close();
    }
}