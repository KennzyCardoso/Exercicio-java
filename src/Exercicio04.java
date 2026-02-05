import java.util.Scanner;

public class Exercicio04 {
    public static void main(String[] args) {
        // Inverta uma string sem usar StringBuilder.reverse()
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite uma palavra");
        String palavra = scanner.next().trim();

        String invertida = "";
        for (int i = palavra.length() - 1; i >= 0; i--) {
            invertida += palavra.charAt(i);
        }
        System.out.println(invertida);
    }
}
