import java.util.Scanner;

public class Ej1 {
    public static String convierteEnPalotes(int n) {
        String numero = String.valueOf(n);
        String resultado = "";
        for (int i = 0; i < numero.length(); i++) {
            int digito = numero.charAt(i) - '0';
            if (i > 0) {
                resultado = resultado + "- ";
            }
            for (int j = 0; j < digito; j++) {
                resultado = resultado + "| ";
            }
        }
        return resultado.trim();
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Introduce un número:");
        int n = teclado.nextInt();
        System.out.println(convierteEnPalotes(n));
        teclado.close();
    }
}
