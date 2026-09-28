package UD01.Arrays;

import java.util.Random;
import java.util.Scanner;

public class A11 {
    public static void main(String[] args) {
        Random rand = new Random();
        Scanner sc = new Scanner(System.in);

        int[] array = new int[100];
        for (int i = 0; i < array.length; i++) {
            array[i] = rand.nextInt(0, 21);
        }
        for (int i : array) {
            System.out.print(i + "\t");
        }

        System.out.println("\nIntroduce un valor a cambiar:");
        int v1 = sc.nextInt();
        System.out.println("Introduce el valor que cambia");
        int v2 = sc.nextInt();

        System.out.println("Cambiando valores....");
        for (int i = 0; i < array.length; i++) {
            if (array[i] == v1) {
                array[i] = v2;
            }
        }

        for (int j : array) {
            System.out.print(j + "\t");
        }
    }
}
