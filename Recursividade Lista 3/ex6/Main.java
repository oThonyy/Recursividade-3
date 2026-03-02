import java.util.Scanner;

public class Main {

    public static long fatorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * fatorial(n - 1);
    }

    public static double somatoria(int n) {
        // Condição de parada: quando n for 1
        if (n == 1) {
            return 1.0;
        }

        // Relação de recorrência:
        // S(n) = S(n-1) + 1/n!
        return somatoria(n - 1) + 1.0 / fatorial(n);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número inteiro positivo: ");
        int n = sc.nextInt();

        double resultado = somatoria(n);
        System.out.println("Resultado da somatória: " + resultado);
        sc.close();
    }
}
