public class InvertirArreglo {
    public static void main(String[] args) {
        int[] arreglo = {1, 2, 3, 4, 5};
        int[] invertido = new int[arreglo.length];
        // Recorrer desde el final y copiar al nuevo arreglo
        for (int i = 0; i < arreglo.length; i++) {
            invertido[i] = arreglo[arreglo.length - 1 - i];
        }
        // Mostrar resultado
        System.out.print("Arreglo invertido: ");
        for (int num : invertido) {
            System.out.print(num + " ");
        }
    }
}
