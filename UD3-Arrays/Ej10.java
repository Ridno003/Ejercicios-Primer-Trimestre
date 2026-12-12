import java.util.Scanner;

public class Ej10 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[] numeros = new int[20];
        for (int i = 0; i < 20; i++) {
            numeros[i] = (int) (Math.random() * 401);
            System.out.print(numeros[i] + " ");
        }
        System.out.println();
        System.out.println("¿Qué números quiere resaltar? (1 - los múltiplos de 5, 2 - los múltiplos de 7):");
        int opcion = teclado.nextInt();
        for (int i = 0; i < 20; i++) {
            if ((opcion == 1 && numeros[i] % 5 == 0) || (opcion == 2 && numeros[i] % 7 == 0)) {
                System.out.print("[" + numeros[i] + "] ");
            } else {
                System.out.print(numeros[i] + " ");
            }
        }
        System.out.println();
        teclado.close();
    }
}
