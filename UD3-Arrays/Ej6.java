import java.util.Scanner;

public class Ej6 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Introduce el número de alumnos:");
        int alumnos = teclado.nextInt();
        double[] notas = new double[alumnos];
        double suma = 0;
        for (int i = 0; i < alumnos; i++) {
            System.out.println("Introduce la nota del alumno " + (i + 1) + ":");
            notas[i] = teclado.nextDouble();
            suma = suma + notas[i];
        }
        double media = suma / alumnos;
        System.out.println("La nota media del grupo es: " + media);
        System.out.println("Alumnos con nota superior a la media:");
        for (int i = 0; i < alumnos; i++) {
            if (notas[i] > media) {
                System.out.println("Alumno " + (i + 1) + ": " + notas[i]);
            }
        }
        teclado.close();
    }
}
