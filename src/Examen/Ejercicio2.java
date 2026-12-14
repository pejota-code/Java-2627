package Examen;

public class Ejercicio2 {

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

        int maximo=0;
        for (int i = 0; i < temperaturas.length; i++) {
                if (temperaturas[i][1]>maximo){
                    maximo=temperaturas[i][1];
                }

        }

        System.out.println("Temperatura media mas alta: " + maximo + "ºC");
        for (int i = 0; i < temperaturas.length; i++) {
                if (temperaturas[i][1] == maximo) {
                    System.out.println("- " + meses[i]);
            }
        }


    }
}