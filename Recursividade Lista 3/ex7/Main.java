import java.util.Scanner;

public class Main {

    public static int somaDigitos(int n) {
        if (n < 10) {
            return n;
        }
        return (n % 10) + somaDigitos(n / 10);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um número inteiro: ");
        int numero = sc.nextInt();

        numero = Math.abs(numero);

        int resultado = somaDigitos(numero);
        System.out.println("Soma dos dígitos: " + resultado);
        sc.close();
    }
}
