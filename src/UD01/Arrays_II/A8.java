package UD01.Arrays_II;

import java.util.Random;

public class A8 {
    static void main() {
        Random rand = new Random();
        int[][] array = new int[10][10];

        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                array[i][j] = rand.nextInt(200, 301);
                System.out.print(array[i][j] + "\t");
            }
            System.out.println();
        }
        System.out.println();
        System.out.println("Recogiendo numeros de la diagonal...");
        for (int i = 0; i < 10; i++) {
            System.out.print(array[i][i] + "\t");
        }
        System.out.println();
        int maximo = 0;
        int minimo = 300;
        int suma = 0;
        for (int i = 0; i < 10; i++) {
            if (array[i][i] > maximo) {
                maximo = array[i][i];
            }
            if (array[i][i] < minimo) {
                minimo = array[i][i];
            }
            suma += array[i][i];

        }
        int media = suma / array.length;

        System.out.println("\t-Maximo: " + maximo);
        System.out.println("\t-Minimo: " + minimo);
        System.out.println("\t-Media: " + media);
    }
}
