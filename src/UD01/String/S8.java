package UD01.String;

import java.util.Arrays;
import java.util.Scanner;

public class S8 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String cad;
        do {
            System.out.println("Introduce la cadena de texto");
            cad = sc.nextLine();
        } while (cad.isEmpty());
        String[] palabras = cad.split(" ");

        for (int i = 0; i < palabras.length; i++) {
            palabras[i].substring(0).toUpperCase();
        }

        System.out.println(Arrays.toString(palabras));
    }
}
