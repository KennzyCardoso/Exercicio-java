import java.util.Scanner;

public class Exercicio03 {
    public static void main(String[] args) {
        //Remova todos os espaços de uma string
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite uma frase");
        String frase = scanner.nextLine().replaceAll("\\s", "").trim();

        System.out.println("Segue a frase em espaços em branco: "+frase);

        scanner.close();
    }
}
