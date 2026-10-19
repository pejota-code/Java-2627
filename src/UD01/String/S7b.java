package UD01.String;

import java.util.Scanner;

public class S7b {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String cadena;

        do {
            System.out.print("Ingrese la cadena: ");
            cadena = sc.nextLine().trim();

            if (cadena.isEmpty()) {
                System.out.println("La cadena esta vacia.");
            }
        } while (cadena.isEmpty());

        String[] cantPalabras = cadena.split(" ");

        System.out.println("Hay " + cantPalabras.length + " palabras");

    }
}
