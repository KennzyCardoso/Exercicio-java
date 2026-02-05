import java.util.Scanner;

public class Exercicio13 {
    public static void main(String[] args) {
        // Calcule a média de um array
        Scanner scanner = new Scanner(System.in);
        double[] nota = new double[4];
        double mediaNota = 0;
        double somaNotas = 0;
        for (int i=0; i < nota.length; i++){
            System.out.println("Digite a nota "+(i+1));
            nota[i] = scanner.nextDouble();
            somaNotas += nota[i];
        }
        mediaNota = somaNotas / nota.length;

        System.out.println("A media das notas é: "+mediaNota);
        scanner.close();
    }
}
