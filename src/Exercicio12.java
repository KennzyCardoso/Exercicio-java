import java.util.Scanner;

public class Exercicio12 {
    public static void main(String[] args) {
        // leia 10 números e calcule a soma total
        Scanner scanner = new Scanner(System.in);
        float[] numeros = new float[10];
        float somaNumeros = 0;
        for (int i=0; i < numeros.length; i++){
            System.out.println("Digite o numero "+i);
            numeros[i] = scanner.nextFloat();
            somaNumeros += numeros[i];
        }
        System.out.println("A soma do números é igual: "+somaNumeros);
        scanner.close();
    }
}
