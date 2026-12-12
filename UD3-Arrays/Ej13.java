public class Ej13 {
    public static void main(String[] args) {
        String[] paises = {"España", "Rusia", "Japón", "Australia"};
        int[][] estaturas = new int[4][10];
        System.out.println("\t\t\t\t\t\t\t\t\t\t\t\tMED\tMIN\tMAX");
        for (int i = 0; i < 4; i++) {
            int suma = 0;
            int minima = 210;
            int maxima = 140;
            System.out.print(paises[i] + ":\t");
            for (int j = 0; j < 10; j++) {
                estaturas[i][j] = 140 + (int) (Math.random() * 71);
                suma = suma + estaturas[i][j];
                if (estaturas[i][j] < minima) {
                    minima = estaturas[i][j];
                }
                if (estaturas[i][j] > maxima) {
                    maxima = estaturas[i][j];
                }
                System.out.print(estaturas[i][j] + " ");
            }
            System.out.println("|\t" + suma / 10 + "\t" + minima + "\t" + maxima);
        }
    }
}
