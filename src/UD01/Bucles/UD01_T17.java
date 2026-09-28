package UD01.Bucles;

import java.util.Scanner;

public class UD01_T17 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un nimero entero positivo de varias cifras:");
        int n = sc.nextInt();

        int divisor = 1;
        while (n / divisor >= 10) {
            divisor *= 10;
        }
        System.out.print("Los digitos del número introducido son: ");
        int resto = n;
        while (divisor >= 1) {
            int cifra = resto / divisor;
            System.out.print(cifra);

            if (divisor > 1) {
                System.out.print(" - ");
            }
            resto = resto % divisor;
            divisor /= 10;
        }
    }
}
