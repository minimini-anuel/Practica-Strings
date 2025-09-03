import java.util.Scanner;

public class Rut {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingresa un RUT con guión (ejemplo: 12345678-9): ");
        String rut = sc.nextLine();
        String digitoVerificador = rut.substring(rut.length() - 1);
        System.out.println("El dígito verificador es: " + digitoVerificador);
    }
}