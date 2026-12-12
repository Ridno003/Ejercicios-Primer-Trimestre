public class BibliotecaArrays {
    public static int[] generaArrayInt(int n, int minimo, int maximo) {
        int[] resultado = new int[n];
        for (int i = 0; i < n; i++) {
            resultado[i] = minimo + (int) (Math.random() * (maximo - minimo + 1));
        }
        return resultado;
    }

    public static int minimoArrayInt(int[] a) {
        int minimo = a[0];
        for (int i = 1; i < a.length; i++) {
            if (a[i] < minimo) {
                minimo = a[i];
            }
        }
        return minimo;
    }

    public static int maximoArrayInt(int[] a) {
        int maximo = a[0];
        for (int i = 1; i < a.length; i++) {
            if (a[i] > maximo) {
                maximo = a[i];
            }
        }
        return maximo;
    }

    public static double mediaArrayInt(int[] a) {
        int suma = 0;
        for (int i = 0; i < a.length; i++) {
            suma = suma + a[i];
        }
        return (double) suma / a.length;
    }

    public static boolean estaEnArrayInt(int[] a, int numero) {
        for (int i = 0; i < a.length; i++) {
            if (a[i] == numero) {
                return true;
            }
        }
        return false;
    }

    public static int posicionEnArray(int[] a, int numero) {
        for (int i = 0; i < a.length; i++) {
            if (a[i] == numero) {
                return i;
            }
        }
        return -1;
    }

    public static int[] volteaArrayInt(int[] a) {
        int[] resultado = new int[a.length];
        for (int i = 0; i < a.length; i++) {
            resultado[i] = a[a.length - 1 - i];
        }
        return resultado;
    }

    public static int[] rotaDerechaArrayInt(int[] a, int n) {
        int[] resultado = new int[a.length];
        for (int i = 0; i < a.length; i++) {
            resultado[(i + n) % a.length] = a[i];
        }
        return resultado;
    }

    public static int[] rotaIzquierdaArrayInt(int[] a, int n) {
        int[] resultado = new int[a.length];
        for (int i = 0; i < a.length; i++) {
            resultado[i] = a[(i + n) % a.length];
        }
        return resultado;
    }
}
