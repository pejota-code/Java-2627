package UD01.Bucles;

import java.util.Scanner;

public class UD01_T7 {
    public static void main(String[] args) {
        int n;
        Scanner sc = new Scanner(System.in);
        int suma = 0;
        int i = 0;
        do {
            System.out.print("Introduce un numero (introduzca un numero negativo para finalizar): ");
            n = sc.nextInt();
            if (n < 0) {
                System.out.println("Finalizando...");
            } else {
                suma += n;
                i++;
            }
        } while (n>0);
        int media = suma / i;

        System.out.println("La media de los números introducidos es: " + media);
    }
}
