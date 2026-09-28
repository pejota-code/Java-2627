package UD01.Bucles;

import java.util.Scanner;

public class UD01_T13 {
    public static void main(String[] args) {
        int n;
        Scanner sc = new Scanner(System.in);
        int suma = 0;
        int contador = 0;
        boolean pasado = false;
        do {
            System.out.print("Introduce un número: ");
            n = sc.nextInt();
            if (suma <= 10000) {
                suma += n;
                contador++;
            } else {
                pasado = true;
            }
        } while (!pasado);
        int media = suma / contador;
        System.out.println("Resultado final: " + suma);
        System.out.println("Media final: " + media);
        System.out.println("Numeros introducidos: " + contador);
    }
}
