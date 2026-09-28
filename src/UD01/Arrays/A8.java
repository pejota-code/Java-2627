package UD01.Arrays;

import java.util.Scanner;

public class A8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int P;
        int Q;
        do {
            System.out.println("Introduce un valor para P:");
            P = sc.nextInt();
            System.out.println("Introduce un valor para Q:");
            Q = sc.nextInt();
            if (P > Q) {
                System.out.println("Q debe ser mayor o igual que P");
            }
        } while (P > Q);
        int[] array = new int[Q - P + 1];

        for (int i = 0; i < array.length; i++) {
            array[i] = P + i;
        }
        for (int i : array) {
            System.out.print(i + "\t");
        }
    }
}
