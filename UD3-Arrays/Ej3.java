import java.util.Scanner;

public class Ej3 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String[] palabras = {"casa", "coche", "sol", "perro", "camion", "pelota"};
        System.out.println("Introduce un carácter:");
        char letra = teclado.nextLine().charAt(0);
        System.out.println("Strings que empiezan por " + letra + ":");
        for (int i = 0; i < palabras.length; i++) {
            if (palabras[i].charAt(0) == letra) {
                System.out.println(palabras[i]);
            }
        }
        teclado.close();
    }
}
