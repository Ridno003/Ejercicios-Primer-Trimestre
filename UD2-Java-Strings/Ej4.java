import java.util.Scanner;

public class Ej4 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Introduce una frase:");
        String frase = teclado.nextLine();
        int palabras = 0;
        for (int i = 0; i < frase.length(); i++) {
            if (frase.charAt(i) != ' ' && (i == 0 || frase.charAt(i - 1) == ' ')) {
                palabras++;
            }
        }
        System.out.println("La frase tiene " + palabras + " palabras");
        teclado.close();
    }
}
