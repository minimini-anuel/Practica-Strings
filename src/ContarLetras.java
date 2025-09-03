import java.util.Scanner;

public class ContarLetras {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Pedir palabra
        System.out.print("Ingresa una palabra: ");
        String palabra = sc.nextLine();
        // Pedir letra
        System.out.print("Ingresa una letra: ");
        char letra = sc.next().charAt(0);
        int contador = 0;
        // Recorrer la palabra y contar
        for (int i = 0; i < palabra.length(); i++) {
            if (palabra.charAt(i) == letra) {
                contador++;
            }
        }
        System.out.println("La letra '" + letra + "' aparece " + contador + " veces en la palabra.");
    }
}