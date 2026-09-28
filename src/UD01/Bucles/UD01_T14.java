package UD01.Bucles;

import java.util.Scanner;

public class UD01_T14 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int n;
        System.out.println("Introduce un número:");
        n = input.nextInt();
        System.out.println("Calculando multiplos de 3 entre 1 y " + n + "...");
        for (int i = 1; i < n; i++) {
            if (i % 3 == 0) {

                System.out.println("-" + i);
            }
        }
    }
}
