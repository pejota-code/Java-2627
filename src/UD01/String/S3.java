package UD01.String;

import java.util.Scanner;

public class S3 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String nombre, a1, a2;

        System.out.print("Introduce el Nombre: ");
        nombre = sc.nextLine();
        System.out.print("Introduce el primer apellido: ");
        a1 = sc.nextLine();
        System.out.print("Introduce el segundo apellido: ");
        a2 = sc.nextLine();

        String acronimo = nombre.substring(0, 3).toUpperCase() + a1.substring(0, 3).toUpperCase() + a2.substring(0, 3).toUpperCase();

        System.out.println("Mostrando acronimo: " + acronimo);

    }
}
