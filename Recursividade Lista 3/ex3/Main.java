import java.util.Scanner;

public class Main {

    public static String inverter(String texto) {
        // Condição de parada: quando a string estiver vazia ou com um único caractere
        if (texto.length() <= 1) {
            return texto;
        }

        // Relação de recorrência:
        // f(s) = último caractere + f(s sem o último caractere)
        return texto.substring(texto.length() - 1) +
               inverter(texto.substring(0, texto.length() - 1));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite uma palavra: ");
        String entrada = sc.nextLine();

        String resultado = inverter(entrada);
        System.out.println("Invertida: " + resultado);
        sc.close();
    }
}
