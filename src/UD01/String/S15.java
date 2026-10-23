package UD01.String;

import java.util.Scanner;

public class S15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String cadena;
        do {
            System.out.print("Ingrese la cadena: ");
            cadena = sc.nextLine().strip();

            if (cadena.isEmpty()) {
                System.out.println("La cadena esta vacia.");
            }
        } while (cadena.isEmpty());

        int cantPalabras = 1;

        for (int i = 0; i < cadena.length(); i++) {
            if (cadena.charAt(i) == ' ') {
                cantPalabras++;
            }
        }
        System.out.println("Hay " + cantPalabras + " palabras");

    }

}
