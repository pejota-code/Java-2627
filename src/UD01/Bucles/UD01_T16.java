package UD01.Bucles;

import java.util.Scanner;

public class UD01_T16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un número entero positivo:");
        int n = sc.nextInt();
        for (int i = n; i < n + 5; i++) {
            boolean esPrimo = true;

            if (i < 2) {
                esPrimo = false;
            } else {
                for (int j = 2; j < i; j++) {
                    if (i % j == 0) {
                        esPrimo = false;
                    }
                }
            }
            if (esPrimo) {
                System.out.println(i + " es primo");
            } else {
                System.out.println(i + " no es primo");
            }
        }

    }

}