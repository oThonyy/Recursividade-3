import java.util.Scanner;

public class Main {

    public static String converterBinario(int n) {
        // Condição de parada: quando n for 0 ou 1
        if (n <= 1) {
            return String.valueOf(n);
        }

        // Relação de recorrência:
        // f(n) = f(n/2) + (n % 2)
        return converterBinario(n / 2) + String.valueOf(n % 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numero;
        do {
            System.out.print("Digite um número até 2000: ");
            numero = sc.nextInt();
        } while (numero < 0 || numero > 2000);

        String binario = converterBinario(numero);
        System.out.println("Em binário: " + binario);
        sc.close();
    }
}
