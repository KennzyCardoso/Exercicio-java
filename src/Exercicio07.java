import java.util.Scanner;

public class Exercicio07 {
    public static void main(String[] args) {
        // Converta uma frase para camelCase
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite uma frase");
        String frase = scanner.nextLine().trim().toLowerCase();
        String[] palavras = frase.split(" ");
        String camelCase = "";
        for (int i = 0; i < palavras.length; i++) {
            String palavra = palavras[i];
            if (i == 0) {
                camelCase += palavra;
            } else {
                camelCase += Character.toUpperCase(palavra.charAt(0)) + palavra.substring(1);
            }
        }
        System.out.println("CamelCase: " + camelCase);
        scanner.close();
    }
}
