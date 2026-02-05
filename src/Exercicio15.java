import java.util.Scanner;

public class Exercicio15 {
    public static void main(String[] args) {
        // Verifique se um número informado existe no array
        Scanner scanner = new Scanner(System.in);
        int[] arrayNumeros = new int[10];
        boolean existe = false;
        int buscarNumero = 0;
        for (int i = 0; i < arrayNumeros.length; i++){
            System.out.println("Digite o número "+(i+1));
            arrayNumeros[i] = scanner.nextInt();
        }
        System.out.println("\nQual número quer encontrar ?");
        buscarNumero = scanner.nextInt();
        for (int n:arrayNumeros) {
            if (n == buscarNumero){
                existe = true;
                break;
            }
        }
        System.out.println("O número " + buscarNumero + " existe? " + existe);
        scanner.close();
    }
}
