import java.util.Scanner;

public class Exercicio11 {
    public static void main(String[] args) {
        // Leia 10 números e imprima o maior
        Scanner scanner = new Scanner(System.in);
        int maiorNumero = Integer.MIN_VALUE;
        int numero;
        System.out.println("Digite 10 números:");
        for (int i = 0; i < 10; i++){
            System.out.println("Número "+(i+1)+": ");
            numero = scanner.nextInt();
            if(numero > maiorNumero) {
                maiorNumero = numero;
            }
            System.out.println("O maior número é: "+maiorNumero);
        }
        scanner.close();
    }
}
