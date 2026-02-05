import java.util.Scanner;

public class Exercicio08 {
    public static void main(String[] args) {
        // Converta toda string para maiúscula e depois minúscula
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite uma Frase");
        String frase = scanner.nextLine().trim();
        System.out.println("Essa é a frase toda maiuscula: "+frase.toUpperCase());
        System.out.println("Essa é a frase toda minuscula: "+frase.toLowerCase());
        scanner.close();
    }
}
