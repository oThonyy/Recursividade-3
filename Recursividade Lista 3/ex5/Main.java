import java.util.Scanner;

public class Main {

    public static int fibonacci(int n) {
        // Condição de parada: se n for 1 ou 2
        if (n == 1 || n == 2) {
            return 1;
        }

        // Relação de recorrência:
        // f(n) = f(n-1) + f(n-2)
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int posicao;
        do {
            System.out.print("Digite a posição da série (até 20): ");
            posicao = sc.nextInt();
        } while (posicao < 1 || posicao > 20);

        int resultado = fibonacci(posicao);
        System.out.println("Valor na posição: " + resultado);
        sc.close();
    }
}
