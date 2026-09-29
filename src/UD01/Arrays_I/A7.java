package UD01.Arrays_I;

import java.util.Scanner;

public class A7 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un valor para N:");
        int N = sc.nextInt();
        System.out.println("Introduce un valor para M:");
        int M = sc.nextInt();
        int[] array = new int[N];

        for (int i = 0; i < array.length; i++) {
            array[i] = M;
        }
        for (int i : array) {
            System.out.print(i + "\t");
        }
    }
}
