public class MayorNumero {
    public static void main(String[] args) {
        int[] numeros = {12, 45, 7, 89, 23, 67};
        int max = numeros[0]; // Primer valor del arreglo
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > max) {
                max = numeros[i];
            }
        }
        System.out.println("El número mayor en el arreglo es: " + max);
    }
}

