import java.util.Random;
import java.util.Scanner;

public class JogoAdivinhacao {
    public static void main(String[] args) {
        int NumAleatorio = new Random().nextInt(100);
        System.out.println(NumAleatorio);
        Scanner leitor = new Scanner(System.in);
        int chute;
        int tentativas = 0;
        final int MAX_TENTATIVAS = 5;

        while (tentativas < MAX_TENTATIVAS) {
            System.out.println("Digite um número de 1 a 100: ");
            chute = leitor.nextInt();
            tentativas++;

            if (chute == NumAleatorio) {
                System.out.println("Parabéns você acertou");
                break;
            } else if (chute < NumAleatorio) {
                System.out.println("O numero aleatório é maior.");
            } else {
                System.out.println("O numero aleatório é menor.");
            }
        }

        if (tentativas == MAX_TENTATIVAS) {
            String mensagem = """
                    Tentativas esgotadas!
                    O numero aleatório era: %d""".formatted(NumAleatorio);
            System.out.println(mensagem);
        }

    }
}
