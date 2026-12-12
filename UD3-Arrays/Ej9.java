public class Ej9 {
    public static void main(String[] args) {
        int[] numeros = new int[20];
        int[] resultado = new int[20];
        for (int i = 0; i < 20; i++) {
            numeros[i] = (int) (Math.random() * 101);
            System.out.print(numeros[i] + " ");
        }
        System.out.println();
        int posicion = 0;
        for (int i = 0; i < 20; i++) {
            if (numeros[i] % 2 == 0) {
                resultado[posicion] = numeros[i];
                posicion++;
            }
        }
        for (int i = 0; i < 20; i++) {
            if (numeros[i] % 2 != 0) {
                resultado[posicion] = numeros[i];
                posicion++;
            }
        }
        for (int i = 0; i < 20; i++) {
            System.out.print(resultado[i] + " ");
        }
        System.out.println();
    }
}
