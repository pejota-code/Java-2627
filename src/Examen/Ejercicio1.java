package Examen;

public class Ejercicio1 {

    public static void main(String[] args) {

        String[] meses = {"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
                "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"};

        int[] temperaturas = {8, 9, 12, 14, 17, 21, 24, 24, 20, 15, 11, 6};

        int maximo = 0;

        for (int i = 0; i < temperaturas.length; i++) {
            if (temperaturas[i] > maximo) {
                maximo = temperaturas[i];
            }
        }

        int minimo = maximo;

        for (int i = 0; i < temperaturas.length; i++) {
            if (temperaturas[i] < minimo) {
                minimo = temperaturas[i];
            }
        }

        System.out.println("Temperatura media mas alta: " + maximo + "ºC");
        for (int i = 0; i < meses.length; i++) {
            if (temperaturas[i] == maximo) {
                System.out.println("- " + meses[i]);
            }
        }

        System.out.println("\nTemperatura media mas baja: " + minimo + "ºC");
        for (int i = 0; i < meses.length; i++) {
            if (temperaturas[i] == minimo) {
                System.out.println("- " + meses[i]);
            }
        }


    }
}