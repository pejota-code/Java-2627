package UD01.Arrays_II;

import java.util.Random;

public class A9 {
    static void main() {
        Random rand = new Random();
        String[] pais = {"España", "Rusia", "Japón", "Australia"};
        int[][] alturas = new int[4][10];

        for (int i = 0; i < alturas.length; i++) {
            for (int j = 0; j < alturas[i].length; j++) {
                alturas[i][j] = rand.nextInt(140, 211);
            }
        }

        for (int i = 0; i < alturas.length; i++) {
            System.out.print(pais[i] + ":\t");
            for (int j = 0; j < alturas[i].length; j++) {
                System.out.print(alturas[i][j] + "\t");
            }
            System.out.println();
        }
        for (int i = 0; i < alturas.length; i++) {
            int maxima = 0;
            int minima = 210;
            int suma = 0;
            for (int j = 0; j < alturas[i].length; j++) {
                if (alturas[i][j] > maxima) {
                    maxima = alturas[i][j];
                }
                if (alturas[i][j] < minima) {
                    minima = alturas[i][j];
                }
                suma += alturas[i][j];
            }
            int media = suma / alturas[i].length;
            System.out.println("Estadisticas de altura en " + pais[i] + ":");
            System.out.println("\t-Maxima: " + maxima);
            System.out.println("\t-Minima: " + minima);
            System.out.println("\t-Media: " + media);
            System.out.println();
        }

    }
}
