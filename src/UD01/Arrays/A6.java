package UD01.Arrays;

import java.util.Scanner;

public class A6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[9];
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Introduce el numero real:");
            arr[i] = sc.nextInt();
        }
        int max = 0;
        int min = 0;

        for (int i : arr) {
            if (i > max) {
                max = i;
            }
            if (i < min) {
                min = i;
            }
        }
        System.out.println("Numero maximo del array: " + max);
        System.out.println("Numero minimo del array: " + min);
    }
}
