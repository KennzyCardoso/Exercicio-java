import java.util.Scanner;

public class Exercicio02 {
    public static void main(String[] args) {
        //Conte quantas vogais existem em uma string
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite uma Palavra");
        String palavra = scanner.next().trim().toLowerCase();

        int contador = 0;

        String vogais = "aeiou";

        for (int i = 0; i < palavra.length(); i++) {
            if (vogais.contains(palavra.charAt(i) + "")) {
                contador++;
            }
        }
        System.out.println("A palavra \"" + palavra + "\" possui " + contador + " vogais.");

        scanner.close();

    }
}
