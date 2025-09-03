public class Strings {
    public static void main(String[] args) {
        String saludo = "Bienvenido ";
        String nombre = "Pepe";

        System.out.println(saludo + nombre);

        String a = "Hola";
        String b = new String("Hola");
        System.out.println(a==b);
        System.out.println(a.equals(b));

        System.out.println(".length()");
        System.out.println(saludo.length());

        System.out.println("Comprara ignorando mayúsculas y minúsculas");
        System.out.println(a.equalsIgnoreCase("hola"));

        System.out.println("Compara cadenas en orden alfabetico (diccionario)");
        System.out.println(saludo.compareTo(nombre));

        System.out.println("Elimina espacios antes y despues del texto");
        System.out.println(saludo.trim()+nombre);

        System.out.println("Devuelve el caracter en una posición (inicia en 0)");
        System.out.println(saludo.charAt(4));

        System.out.println("Convierte el texto en un arreglo");
        char[] arreglo = saludo.toCharArray();

        for (char letra : arreglo) {
            System.out.println(letra);
        }

        System.out.println("Devuelve la subcadena de un texto");
        System.out.println(saludo.substring(0, 3));

        System.out.println("Indica la posición donde aparece un texto por primera vez");
        String frase = "Pensamiento computacional";
        System.out.println(frase.indexOf("compu"));

        System.out.println("Divide un texto en partes segun un separador.");
        String[] arreglo2 = frase.split(" ");
        System.out.println(arreglo2[0]);
        System.out.println(arreglo2[1]);

    }

}