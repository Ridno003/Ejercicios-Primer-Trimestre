import java.util.Scanner;

public class Ej8 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[] numeros = new int[100];
        for (int i = 0; i < 100; i++) {
            numeros[i] = (int) (Math.random() * 21);
            System.out.print(numeros[i] + " ");
        }
        System.out.println();
        System.out.println("Introduce el valor a cambiar:");
        int viejo = teclado.nextInt();
        System.out.println("Introduce el valor nuevo:");
        int nuevo = teclado.nextInt();
        for (int i = 0; i < 100; i++) {
            if (numeros[i] == viejo) {
                numeros[i] = nuevo;
            }
        }
        for (int i = 0; i < 100; i++) {
            System.out.print(numeros[i] + " ");
        }
        System.out.println();
        teclado.close();
    }
}
