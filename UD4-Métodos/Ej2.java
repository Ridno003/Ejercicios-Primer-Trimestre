import java.util.Scanner;

public class Ej2 {
    public String convierteEnPalabras(int n) {
        String[] palabras = {"cero", "uno", "dos", "tres", "cuatro", "cinco", "seis", "siete", "ocho", "nueve"};
        String numero = String.valueOf(n);
        String resultado = "";
        for (int i = 0; i < numero.length(); i++) {
            int digito = numero.charAt(i) - '0';
            resultado = resultado + palabras[digito];
            if (i < numero.length() - 1) {
                resultado = resultado + ", ";
            }
        }
        return resultado;
    }

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Ej2 programa = new Ej2();
        System.out.println("Introduce un número:");
        int n = teclado.nextInt();
        System.out.println(programa.convierteEnPalabras(n));
        teclado.close();
    }
}
