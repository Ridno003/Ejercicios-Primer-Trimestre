import java.util.Scanner;

public class Ej1 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[] numeros = {3, 5, 3, 8, 1, 3, 9, 5};
        System.out.println("Introduce un número entero:");
        int valor = teclado.nextInt();
        int veces = 0;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == valor) {
                veces++;
            }
        }
        System.out.println("El número " + valor + " aparece " + veces + " veces");
        teclado.close();
    }
}
