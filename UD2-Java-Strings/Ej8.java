import java.util.Scanner;

public class Ej8 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Introduce una cadena:");
        String cadena = teclado.nextLine();
        String resultado = "";
        for (int i = 0; i < cadena.length(); i++) {
            char letra = cadena.charAt(i);
            if (Character.isUpperCase(letra)) {
                resultado = resultado + Character.toLowerCase(letra);
            } else {
                resultado = resultado + Character.toUpperCase(letra);
            }
        }
        System.out.println("Resultado: " + resultado);
        teclado.close();
    }
}
