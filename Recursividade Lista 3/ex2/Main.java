import java.util.Scanner;

public class Main {

    public static int contarOcorrencias(int numero, int digito) {
        // Condição de parada: quando numero for 0
        if (numero == 0) {
            return 0;
        }

        // Relação de recorrência:
        // f(n) = (1 se último dígito for igual ao procurado, senão 0) + f(n/10)
        int resto = numero % 10;
        if (resto == digito) {
            return 1 + contarOcorrencias(numero / 10, digito);
        }
        return contarOcorrencias(numero / 10, digito);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numero;
        do {
            System.out.print("Digite um número entre 10 e 999999: ");
            numero = sc.nextInt();
        } while (numero < 10 || numero > 999999);

        int digito;
        do {
            System.out.print("Digite um dígito entre 0 e 9: ");
            digito = sc.nextInt();
        } while (digito < 0 || digito > 9);

        int resultado = contarOcorrencias(numero, digito);
        System.out.println("O dígito aparece " + resultado + " vez(es).");
        sc.close();
    }
}
