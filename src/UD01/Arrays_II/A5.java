package UD01.Arrays_II;

import java.util.Random;

public class A5 {
    static void main() {
        Random rand = new Random();
        int[][] arr = new int[5][6];
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                arr[i][j] = rand.nextInt(10);
            }
        }

        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                arr[i][5] += arr[i][j];
                arr[4][j] += arr[i][j];
                arr[4][5] += arr[i][j];
            }
        }
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
