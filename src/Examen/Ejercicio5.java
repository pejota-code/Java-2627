package Examen;

import java.util.Arrays;

public class Ejercicio5 {

    public static void main(String[] args) {
        String datos = "Enero 3 8 14; Febrero 3 9 16; Marzo 5 12 19; Abril 7 14 21; Mayo 10 17 24; Junio 13 21 28; " +
                "Julio 15 24 31; Agosto 15 24 32; Septiembre 12 20 27; Octubre 9 15 21; Noviembre 5 11 16; Diciembre 3 8 14";

        String[] meses = new String[12];
        int[][] temperaturas = new int[12][3];

        cargarDatos(datos, meses, temperaturas);

        System.out.println(Arrays.toString(meses));
        System.out.println(Arrays.toString(temperaturas));
    }

    static void cargarDatos(String datos, String[] meses, int[][] temperaturas) {
        String[] separado = datos.split(";");
        if (separado.length < meses.length) {
            return;
        } else {
            System.out.println("Cargando datos...");
            for (int i = 0; i < separado.length; i++) {
                separado[i] = separado[i].trim();
                meses[i] = separado[i].substring(0, separado[i].indexOf(" "));

                String[] partes = separado[i].split(" ");
                temperaturas[i][0] = Integer.parseInt(partes[1]);
                temperaturas[i][1] = Integer.parseInt(partes[2]);
                temperaturas[i][2] = Integer.parseInt(partes[3]);
            }

            for (int i = 0; i < meses.length; i++) {
                System.out.println("Temperaturas de " + meses[i] + ":");
                System.out.println("\t-Minima:" + temperaturas[i][0]);
                System.out.println("\t-Media:" + temperaturas[i][1]);
                System.out.println("\t-Maxima:" + temperaturas[i][2]);

            }
        }

    }


}