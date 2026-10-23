package UD01.String;

import java.util.Scanner;

public class S16 {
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
        String[] palabra = cadena.split(" ");

        int max = 0;
        for (int i = 0; i < palabra.length; i++) {
            if (palabra[i].length() > max) {
                max = palabra[i].length();
            }
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < palabra.length; i++) {
            if (palabra[i].length() == max) {
                sb.append(palabra[i]).append(" ");
            }
        }
        System.out.println("Palabra(s) mas larga(s): " +sb.toString().trim()+ " con " + max + " caracteres");

    }

}
