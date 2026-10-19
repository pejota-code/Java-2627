package UD01.String;

import java.util.Scanner;

public class S4 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String s1;

        System.out.println("Introduce una cadena de texto");
        s1 = sc.nextLine().toLowerCase();

        int cantA = 0, cantE = 0, cantI = 0,
                cantO = 0, cantU = 0;

        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) == 'a') {
                cantA++;
            } else if (s1.charAt(i) == 'e') {
                cantE++;
            } else if (s1.charAt(i) == 'i') {
                cantI++;
            } else if (s1.charAt(i) == 'o') {
                cantO++;
            } else if (s1.charAt(i) == 'u') {
                cantU++;
            }
        }

        System.out.println("Cantidad de 'A': " + cantA);
        System.out.println("Cantidad de 'E': " + cantE);
        System.out.println("Cantidad de 'I': " + cantI);
        System.out.println("Cantidad de 'O': " + cantO);
        System.out.println("Cantidad de 'U': " + cantU);
    }
}
