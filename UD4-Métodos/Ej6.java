import java.util.Arrays;

public class Ej6 {
    public static void main(String[] args) {
        int[] numeros = BibliotecaArrays.generaArrayInt(10, 0, 50);
        System.out.println("Array: " + Arrays.toString(numeros));
        System.out.println("Mínimo: " + BibliotecaArrays.minimoArrayInt(numeros));
        System.out.println("Máximo: " + BibliotecaArrays.maximoArrayInt(numeros));
        System.out.println("Media: " + BibliotecaArrays.mediaArrayInt(numeros));
        System.out.println("¿Está el " + numeros[3] + "? " + BibliotecaArrays.estaEnArrayInt(numeros, numeros[3]));
        System.out.println("¿Está el 99? " + BibliotecaArrays.estaEnArrayInt(numeros, 99));
        System.out.println("Posición del " + numeros[3] + ": " + BibliotecaArrays.posicionEnArray(numeros, numeros[3]));
        System.out.println("Posición del 99: " + BibliotecaArrays.posicionEnArray(numeros, 99));
        System.out.println("Volteado: " + Arrays.toString(BibliotecaArrays.volteaArrayInt(numeros)));
        System.out.println("Rotado 3 a la derecha: " + Arrays.toString(BibliotecaArrays.rotaDerechaArrayInt(numeros, 3)));
        System.out.println("Rotado 3 a la izquierda: " + Arrays.toString(BibliotecaArrays.rotaIzquierdaArrayInt(numeros, 3)));
    }
}
