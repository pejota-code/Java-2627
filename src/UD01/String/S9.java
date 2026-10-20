package UD01.String;

import java.util.Scanner;

public class S9 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String cadena;

        System.out.print("Introduce una cadena de texto: ");
        cadena = sc.nextLine().toLowerCase();

        char letra;
        System.out.print("Introduce la letra a contar: ");
        letra = Character.toLowerCase(sc.next().charAt(0));

        int cantLetra = 0;

        for (int i = 0; i < cadena.length(); i++) {
            if (cadena.charAt(i) == letra) {
                cantLetra++;
            }
        }

        if (cantLetra == 0) {
            System.out.println("No existe la letra la cadena.");
        } else {
            System.out.println("La letra '" + letra + "' se repite: " + cantLetra + " veces");
        }

        System.out.println("Reemplazando la letra '" + letra + "' por un espacio vacio:");
        String espacio = "";
        for (int i = 0; i < cadena.length(); i++) {
            if (cadena.charAt(i) == letra) {
                espacio = cadena.replace(String.valueOf(letra), "");
            }
        }

        System.out.println(espacio);
    }
}
