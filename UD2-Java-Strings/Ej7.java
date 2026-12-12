import java.util.Scanner;

public class Ej7 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Introduce una cadena:");
        String cadena = teclado.nextLine();
        String texto1;
        do {
            System.out.println("Introduce el carácter a sustituir:");
            texto1 = teclado.nextLine();
            if (texto1.length() != 1) {
                System.out.println("Tiene que ser un solo carácter");
            }
        } while (texto1.length() != 1);
        String texto2;
        do {
            System.out.println("Introduce el carácter nuevo:");
            texto2 = teclado.nextLine();
            if (texto2.length() != 1) {
                System.out.println("Tiene que ser un solo carácter");
            }
        } while (texto2.length() != 1);
        char viejo = texto1.charAt(0);
        char nuevo = texto2.charAt(0);
        String resultado = "";
        for (int i = 0; i < cadena.length(); i++) {
            if (cadena.charAt(i) == viejo) {
                resultado = resultado + nuevo;
            } else {
                resultado = resultado + cadena.charAt(i);
            }
        }
        System.out.println("Resultado: " + resultado);
        teclado.close();
    }
}
