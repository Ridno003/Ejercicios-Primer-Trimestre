public class Ej4 {
    public static String convierteArrayEnString(int[] a) {
        String resultado = "";
        for (int i = 0; i < a.length; i++) {
            resultado = resultado + a[i];
        }
        return resultado;
    }

    public static void main(String[] args) {
        int[] a = {};
        int[] b = {8};
        int[] c = {6, 2, 5, 0, 1};
        System.out.println("\"" + convierteArrayEnString(a) + "\"");
        System.out.println("\"" + convierteArrayEnString(b) + "\"");
        System.out.println("\"" + convierteArrayEnString(c) + "\"");
    }
}
