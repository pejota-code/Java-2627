package UD01.String;

import java.util.Scanner;

public class S2 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String t1, t2;
        System.out.println("Introduce la primera cadena de texto:");
        t1 = sc.nextLine();
        System.out.println("Introduce la segunda cadena de texto:");
        t2 = sc.nextLine();

        System.out.println("Comprobando si son iguales...");

        if (t1.equals(t2)) {
            System.out.println("Si son iguales...");
        } else {
            System.out.println("No son iguales...");
        }

        System.out.println("Comprobando si son iguales ignorando mayusculas y minusculas...");
        if (t1.equalsIgnoreCase(t2)) {
            System.out.println("Si son iguales...");
        } else  {
            System.out.println("No son iguales...");
        }
    }
}
