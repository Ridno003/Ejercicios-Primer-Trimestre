public class Ej4 {
    public static void main(String[] args) {
        int[] a = {4, 8, 15, 1, 6};
        int[] b = {7, 2, 11, 18};
        int tamanio;
        if (a.length > b.length) {
            tamanio = a.length;
        } else {
            tamanio = b.length;
        }
        int[] maximos = new int[tamanio];
        for (int i = 0; i < tamanio; i++) {
            if (i < a.length && i < b.length) {
                if (a[i] > b[i]) {
                    maximos[i] = a[i];
                } else {
                    maximos[i] = b[i];
                }
            } else if (i < a.length) {
                maximos[i] = a[i];
            } else {
                maximos[i] = b[i];
            }
        }
        for (int i = 0; i < maximos.length; i++) {
            System.out.print(maximos[i] + " ");
        }
        System.out.println();
    }
}
