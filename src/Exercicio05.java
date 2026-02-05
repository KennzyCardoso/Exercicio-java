import java.util.Scanner;

public class Exercicio05 {
    public static void main(String[] args) {
        // Verifique se uma palavra é palíndromo (ex: “arara”)
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite uma palavra");
        String palavra  = scanner.next().trim().toLowerCase();;
        StringBuilder palavraReverso = new StringBuilder(palavra).reverse();
        boolean palindromo = palavra.equals(palavraReverso.toString());
        if (palindromo){
            System.out.println("A palavra: "+palavra+ " é palindromo");
        }else {
            System.out.println("A palavra: "+palavra+" não é palindromo");
        }
    }
}
