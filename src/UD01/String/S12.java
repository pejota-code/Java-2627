package UD01.String;

import java.util.Arrays;
import java.util.Scanner;

public class S12 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce la primera palabra: ");
        String palabra = sc.nextLine().toLowerCase().replace(" ", "");
        System.out.println("Introduce la segunda palabra: ");
        String palabra2 = sc.nextLine().toLowerCase().replace(" ", "");

        char[] p1= palabra.toCharArray();
        char[] p2=palabra2.toCharArray();

        Arrays.sort(p1);
        Arrays.sort(p2);

        boolean anagrama = true;

        if (p1.length != p2.length) {
            anagrama = false;
        } else {
            for (int i = 0; i < p1.length; i++) {
                if (p1[i] != p2[i]) {
                    anagrama = false;
                }
            }
        }

        if (anagrama) {
            System.out.println("Son anagramas");
        } else  {
            System.out.println("No anagramas");
        }
    }
}
