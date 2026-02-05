import java.util.Scanner;

public class Exercicio10 {
    public static void main(String[] args) {
        // Troque a ordem das palavras em uma frase ("eu gosto de java" -> "java de gosto eu")
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite uma frase");
        String frase = scanner.nextLine().trim();
        String[] palavras = frase.split(" ");
        StringBuilder invertida = new StringBuilder();

        for (int i = palavras.length - 1; i >= 0; i--) {
            invertida.append(palavras[i]).append(" ");
        }

        System.out.println(invertida.toString().trim());
        scanner.close();
    }
}
