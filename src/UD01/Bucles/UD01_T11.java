package UD01.Bucles;

import java.util.Scanner;

public class UD01_T11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 0;
        int contador = 0;
        int sumaImpares = 0;
        int contImpares = 0;
        int mayorPares = 0;

        do {
            System.out.println("Introduce un número:");
            n = sc.nextInt();
            if (n % 2 == 0) {
                if (n > mayorPares) {
                    mayorPares = n;
                }
            } else {
                sumaImpares += n;
                contImpares++;

            }
            contador++;
        } while (n >= 0);
        int mediaImpares = sumaImpares / contImpares;
        System.out.println("Numeros introducidos: " + contador);
        System.out.println("Media de impares: " + mediaImpares);
        System.out.println("Mayor pares: " + mayorPares);
    }
}
