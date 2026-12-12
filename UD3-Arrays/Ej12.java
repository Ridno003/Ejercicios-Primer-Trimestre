public class Ej12 {
    public static void main(String[] args) {
        int[][] num = new int[4][5];
        int[] sumaFila = new int[4];
        int[] sumaColumna = new int[5];
        int total = 0;
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                num[i][j] = (int) (Math.random() * 100);
                sumaFila[i] = sumaFila[i] + num[i][j];
                sumaColumna[j] = sumaColumna[j] + num[i][j];
                total = total + num[i][j];
            }
        }
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(num[i][j] + "\t");
            }
            System.out.println(sumaFila[i]);
        }
        for (int j = 0; j < 5; j++) {
            System.out.print(sumaColumna[j] + "\t");
        }
        System.out.println(total);
    }
}
