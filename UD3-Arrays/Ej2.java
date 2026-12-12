public class Ej2 {
    public static void main(String[] args) {
        String[] palabras = {"casa", "ordenador", "sol", "programacion", "perro"};
        String masLarga = palabras[0];
        for (int i = 1; i < palabras.length; i++) {
            if (palabras[i].length() > masLarga.length()) {
                masLarga = palabras[i];
            }
        }
        System.out.println("El String más largo es: " + masLarga);
    }
}
