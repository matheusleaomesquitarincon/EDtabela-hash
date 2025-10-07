import java.util.HashSet;
import java.util.Scanner;

class Exercicio10 {
    public static void main(String[] args) {
        
        HashSet<Integer> chavesValidas = new HashSet<>();
        Scanner scanner = new Scanner(System.in);
        
        
        System.out.println("Inserindo 8 chaves válidas na tabela hash de tamanho 13...");
        chavesValidas.add(15);
        chavesValidas.add(28);
        chavesValidas.add(41);
        chavesValidas.add(54);
        chavesValidas.add(67);
        chavesValidas.add(80);
        chavesValidas.add(93);
        chavesValidas.add(106);

        System.out.println("Tabela de chaves válidas preenchida.");

        
        System.out.println("\nCoringa forneceu 3 chaves. Verificando...");
        for (int i = 1; i <= 3; i++) {
            System.out.print("Digite a chave " + i + ": ");
            int chaveCoringa = scanner.nextInt();
            
            if (chavesValidas.contains(chaveCoringa)) {
                System.out.println("A chave " + chaveCoringa + " é VÁLIDA. Ciborgue pode prosseguir.");
            } else {
                System.out.println("A chave " + chaveCoringa + " é INVÁLIDA. É uma armadilha do Coringa!");
            }
        }
        
        scanner.close();
    }
}