package UD01.Arrays_I;

import java.util.Scanner;

public class A13 {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce el valor inicial");
        int v = sc.nextInt();
        System.out.println("Introduce el incremento");
        int i = sc.nextInt();
        System.out.println("Introduce el numero de valores a crear");
        int n = sc.nextInt();

        int[] secuencia = new int[n];

        int valor = v;
        for (int j = 0; j < secuencia.length; j++) {
            secuencia[j] = valor;
            valor += i;
        }

        System.out.println("La secuencia es:");
        for (int num : secuencia) {
            System.out.print(num + " ");
        }
    }
}
