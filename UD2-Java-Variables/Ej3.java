public class Ej3 {
    public static void main(String[] args) {
        double a = 2, b = 3, c = 1, d = 5, e = 2, f = 4, g = 6, h = 2, j = 4;
        double m = 1, n = 2, p = 3, q = 5, r = 4, s = 2, x = 7, y = 2;

        double resultadoA = 3.0 / 2 + 4.0 / 3;
        double resultadoB = 1 / (x - 5) - 3 * x * y / 4;
        double resultadoC = 1.0 / 2 + 7;
        double resultadoD = 7 + 1.0 / 2;
        double resultadoE = Math.pow(a, 2) / (b - c) + (d - e) / (f - g * h / j);
        double resultadoF = m / n + p;
        double resultadoG = m + n / (p - q);
        double resultadoH = Math.pow(a, 2) / Math.pow(b, 2) + Math.pow(c, 2) / Math.pow(d, 2);
        double resultadoI = (m + n / p) / (q - r / s);
        double resultadoJ = (3 * a + b) / (c - (d + 5 * e) / (f + g / (2 * h)));
        double resultadoK = (Math.pow(a, 2) + 2 * a * b + Math.pow(b, 2)) / (1 / Math.pow(x, 2) + 2);

        System.out.println("a) " + resultadoA);
        System.out.println("b) " + resultadoB);
        System.out.println("c) " + resultadoC);
        System.out.println("d) " + resultadoD);
        System.out.println("e) " + resultadoE);
        System.out.println("f) " + resultadoF);
        System.out.println("g) " + resultadoG);
        System.out.println("h) " + resultadoH);
        System.out.println("i) " + resultadoI);
        System.out.println("j) " + resultadoJ);
        System.out.println("k) " + resultadoK);
    }
}
