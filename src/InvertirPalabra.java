import java.util.Scanner;
public class InvertirPalabra {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresa una palabra: ");
        String palabra = sc.nextLine();
        String invertida = "";
        // Recorrer desde el último caracter hasta el primero
        for (int i = palabra.length() - 1; i >= 0; i--) {
            invertida += palabra.charAt(i);
        }
        System.out.println("La palabra invertida es: " + invertida);
    }
}