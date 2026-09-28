package UD01.Arrays;

import java.util.Scanner;

public class A3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] n = new int[10];

        for (int i = n.length - 1; i >= 0; i--) {
            System.out.print("Introduce un número en la posición " + (i + 1) + ":");
            n[i] = sc.nextInt();
        }
        System.out.println("Mostrando Array...");

        for (int i : n) {
            System.out.print(i + "\t");
        }
    }
}
