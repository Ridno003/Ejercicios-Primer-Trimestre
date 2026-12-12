import java.util.Scanner;

public class Ej5 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Introduce nombre y apellidos:");
        String nombre = teclado.nextLine();
        String iniciales = "";
        for (int i = 0; i < nombre.length(); i++) {
            if (nombre.charAt(i) != ' ' && (i == 0 || nombre.charAt(i - 1) == ' ')) {
                iniciales = iniciales + Character.toUpperCase(nombre.charAt(i));
            }
        }
        System.out.println("Las iniciales son: " + iniciales);
        teclado.close();
    }
}
