import java.util.Scanner;

public class Exercicio01 {
    // Receba um nome e imprima "Olá, {nome}!"
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Insira seu nome");
        String nome = scanner.nextLine().trim();

        if (nome.isEmpty()){
            System.out.println("Você não digitou nada!");
        }else {
            System.out.println("Olá, "+nome+"!");
        }

        scanner.close();
    }
}
