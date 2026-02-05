import java.util.Scanner;
import java.util.HashMap;
import java.util.Map;

public class Exercicio06 {
    public static void main(String[] args) {
        //Conte quantas vezes uma letra aparece na string
        Scanner scanner = new Scanner((System.in));
        System.out.println("Digite uma palavra");
        String palavra = scanner.next().trim().toLowerCase();
        Map<Character, Integer> frequencia = new HashMap<>();
        for (char c : palavra.toLowerCase().toCharArray()) {
            frequencia.put(c, frequencia.getOrDefault(c, 0) + 1);
        }
        System.out.println(frequencia);

        scanner.close();
    }
}
