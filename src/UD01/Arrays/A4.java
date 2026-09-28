package UD01.Arrays;

import java.util.Scanner;

public class A4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] n = new int[20];

        for (int i = n.length - 1; i >= 0; i--) {
            System.out.print("Introduce un número en la posición " + (i + 1) + ":");
            n[i] = sc.nextInt();
        }
        int sumP = 0;
        int sumN = 0;

        for (int i : n) {
            if (i > 0) {
                sumP += i;
            } else if (i < 0) {
                sumN += i;
            }
        }
        System.out.println("Suma de valores positivos: " + sumP);
        System.out.println("Suma de valores negativos: " + sumN);
    }
}
