package UD01.Bucles;

import java.util.Scanner;

public class UD01_T10 {
    public static void main(String[] args) {
        int n;
        Scanner sc = new Scanner(System.in);
        do {
            System.out.println("Introduce un numero:");
            n = sc.nextInt();
            if (n < 0) {
                System.out.println("Numero invalido");
            }
        } while (n < 0);
        int suma = 0;
        for (int i = n+1; i <=100 ; i++) {
            suma += i;
        }
        System.out.println("La suma de los 100 números siguientes a " + n + " es: " + suma);
    }
}
