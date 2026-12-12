import java.util.Scanner;

public class Ej9 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Introduce una cadena:");
        String cadena = teclado.nextLine();
        System.out.println("Introduce la subcadena:");
        String subcadena = teclado.nextLine();
        if (cadena.contains(subcadena)) {
            System.out.println("La cadena contiene la subcadena");
        } else {
            System.out.println("La cadena no contiene la subcadena");
        }
        teclado.close();
    }
}
