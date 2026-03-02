import java.util.Scanner;

public class Main {

    public static int contarDigitos(int n) {
        // Condição de parada: quando n for menor que 10 (apenas um dígito)
        if (n < 10) {
            return 1;
        }
        // Relação de recorrência: f(n) = 1 + f(n/10)
        return 1 + contarDigitos(n / 10);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número inteiro: ");
        int numero = sc.nextInt();

        numero = Math.abs(numero);

        int resultado = contarDigitos(numero);
        System.out.println("Quantidade de dígitos: " + resultado);
        sc.close();
    }
}
