package UD01.String;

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


        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < palabras.length; i++) {
           palabras[i] = palabras[i].substring(0,1).toUpperCase()+palabras[i].substring(1);

           sb.append(palabras[i]).append(" ");
        }
        sb.toString().trim();

        System.out.println(sb);
    }
}
