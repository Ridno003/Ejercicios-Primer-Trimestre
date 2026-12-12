import java.util.Scanner;

public class Ej3 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Introduce una cadena:");
        String cadena = teclado.nextLine();
        String texto;
        do {
            System.out.println("Introduce un carácter:");
            texto = teclado.nextLine();
            if (texto.length() != 1) {
                System.out.println("Tiene que ser un solo carácter");
            }
        } while (texto.length() != 1);
        char caracter = texto.charAt(0);
        int veces = 0;
        for (int i = 0; i < cadena.length(); i++) {
            if (cadena.charAt(i) == caracter) {
                veces++;
            }
        }
        System.out.println("El carácter aparece " + veces + " veces");
        teclado.close();
    }
}
