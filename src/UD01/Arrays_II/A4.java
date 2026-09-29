package UD01.Arrays_II;

import java.util.Random;
import java.util.Scanner;

public class A4 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        System.out.println("Introduce valor de N");
        int n = sc.nextInt();
        System.out.println("Introduce valor de M");
        int m = sc.nextInt();

        int[][] a = new int[n][m];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                a[i][j] = rand.nextInt(-10, 10);
            }
        }
        int mayores = 0;
        int menores = 0;
        int iguales = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (a[i][j] > 0) {
                    mayores++;
                } else if (a[i][j] < 0) {
                    menores++;
                } else {
                    iguales++;
                }
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(a[i][j] + "\t");
            }
            System.out.println();
        }
        System.out.println("Mayores que cero: " + mayores);
        System.out.println("Menores que cero: " + menores);
        System.out.println("Iguales a cero: " + iguales);
    }
}
