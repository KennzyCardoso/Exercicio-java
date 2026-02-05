import java.util.Scanner;

public class Exercicio09 {
    public static void main(String[] args) {
        // Substitua todas vogais por *
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite uma frase");
        String frase = scanner.nextLine().trim();
        String textoModificado = frase.replaceAll("[aeiouAEIOU]", "*");
        System.out.println("Texto original: "+frase);
        System.out.println("Texto modificado: "+textoModificado);
        scanner.close();
    }
}
