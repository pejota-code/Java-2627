package UD01.Arrays_II;

import java.util.Random;

public class A6 {
    static void main() {
        Random rand = new Random();
        int[][] notas = new int[4][5];

        for (int i = 0; i < notas.length; i++) {
            System.out.print("Alumno " + (i + 1) + "\t");
            for (int j = 0; j < notas[i].length; j++) {
                notas[i][j] = rand.nextInt(1, 11);
                System.out.print(notas[i][j] + "\t");
            }
            System.out.println();
        }

        for (int i = 0; i < notas.length; i++) {
            int maximo = 0;
            int minimo = 10;
            int suma = 0;
            System.out.println("Alumno " + (i + 1) + ": ");
            for (int j = 0; j < notas[i].length; j++) {
                if (notas[i][j] > maximo) {
                    maximo = notas[i][j];
                }
                if (notas[i][j] < minimo) {
                    minimo = notas[i][j];
                }
                suma += notas[i][j];
            }
            int media = suma / notas[i].length;
            System.out.println("\t-Nota minima: " + minimo);
            System.out.println("\t-Nota maxima: " + maximo);
            System.out.println("\t-Nota media: " + media);
        }
    }
}
