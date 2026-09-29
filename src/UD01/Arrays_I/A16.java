package UD01.Arrays_I;

import java.util.Random;
import java.util.Scanner;

public class A16 {
    static void main() {
        Random rand = new Random();
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduciendo codigo para generar un DNI...");
        //int dni = rand.nextInt(10000000, 99999999);
        int dni = sc.nextInt();
        char[] letras = {'T', 'R', 'W', 'A', 'G', 'M', 'Y', 'F', 'P', 'D', 'X', 'B',
                'N', 'J', 'Z', 'S', 'Q', 'V', 'H', 'L', 'C', 'K', 'E'};

        int resto = dni % 23;
        System.out.println("DNI: " + dni + letras[resto]);
    }
}
