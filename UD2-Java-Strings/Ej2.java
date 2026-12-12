import java.util.Scanner;

public class Ej2 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Introduce una cadena:");
        String cadena = teclado.nextLine();
        System.out.println("Introduce la subcadena:");
        String subcadena = teclado.nextLine();
        if (cadena.startsWith(subcadena)) {
            System.out.println("La cadena comienza por la subcadena");
        } else {
            System.out.println("La cadena no comienza por la subcadena");
        }
        teclado.close();
    }
}
