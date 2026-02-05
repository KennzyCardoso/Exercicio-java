import java.util.Scanner;

public class Exercicio14 {
    public static void main(String[] args) {
        // Conte quantos números informados existem no array
        Scanner scanner = new Scanner(System.in);
        int [] numeros = new int[10];
        int contadorPares = 0;
        for (int i = 0; i < numeros.length; i++) {
            System.out.println("Digite o numero inteiro "+ (i+1));
            numeros[i] = scanner.nextInt();
        }
        for (int numero : numeros) {
            if (numero % 2 == 0){
                contadorPares++;
            }
        }
        System.out.println("No array existem "+contadorPares+" números pares.");
        scanner.close();
    }
}
