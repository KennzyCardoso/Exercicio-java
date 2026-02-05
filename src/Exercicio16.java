import java.util.Scanner;

public class Exercicio16 {
    public static void main(String[] args) {
        // Inverta um array manualmente (sem Collections.reverse)
        Scanner scanner = new Scanner(System.in);
        int[] numeros = new int[10];
        for (int i = 0; i < numeros.length; i++){
            System.out.println("Digite um número "+ (i+1));
            numeros[i] = scanner.nextInt();
        }
        for (int i = 0; i < numeros.length/2; i++){
            int temp = numeros[i];
            numeros[i] = numeros[numeros.length-1-i];
            numeros[numeros.length-1-i] = temp;
        }
        for (int valor:numeros){
            System.out.println(valor+" ");
        }
        scanner.close();
    }
}