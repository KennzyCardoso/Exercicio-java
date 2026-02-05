import java.util.Scanner;

public class Exercicio17 {
    public static void main(String[] args) {
        // Multiplique todos os elementos por um valor fornecido
        Scanner scanner = new Scanner(System.in);
        double[] arrayNumeros = new double[5];
        double numeroMultiplicar = 0;
        for (int i = 0; i < arrayNumeros.length; i++){
            System.out.println("Digite o número "+(i+1));
            arrayNumeros[i] = scanner.nextDouble();
        }
        System.out.println("Em quantas vezes que multiplicar o array ?");
        numeroMultiplicar = scanner.nextDouble();
        for (double num : arrayNumeros){
            System.out.println("Array antes da multiplicação "+num+" ");
        }
        for (int i = 0; i < arrayNumeros.length; i++){
            arrayNumeros[i] = arrayNumeros[i] * numeroMultiplicar;
        }
        for (double num : arrayNumeros){
            System.out.println("Array após a multiplicação "+num+" ");
        }
        scanner.close();
    }
}
