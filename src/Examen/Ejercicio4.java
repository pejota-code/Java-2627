package Examen;

public class Ejercicio4 {

    public static void main(String[] args) {
        String[] meses = {"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
                "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"};

        int[][] temperaturas = {
                {3, 8, 14},
                {3, 9, 16},
                {5, 12, 19},
                {7, 14, 21},
                {10, 17, 24},
                {13, 21, 28},
                {15, 24, 31},
                {15, 24, 32},
                {12, 20, 27},
                {9, 15, 21},
                {5, 11, 16},
                {3, 8, 14}};

        int mayorIncremento = 0;
        String mes1 = "";
        String mes2 = "";
        int j = 1;

        for (int i = 0; i < temperaturas.length; i++) {
            int incremento = temperaturas[j][1] - temperaturas[i][1];

            if (incremento > mayorIncremento) {
                mayorIncremento = temperaturas[j][1] - temperaturas[i][1];
                mes1 = meses[i];
                mes2 = meses[j];
            }
            j++;
            if (j == 12) {
                j = 0;
            }
        }
        System.out.println("Mayor incremento de temperatura media entre dos meses consecutivos:");
        System.out.println("- " + mayorIncremento + "ºC");
        System.out.println("- " + mes1 + " y " + mes2);
    }
}