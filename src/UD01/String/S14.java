package UD01.String;

import java.util.Scanner;

public class S14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("introduce un DNI (8 numeros y una letra)");
        String dni = sc.nextLine().toUpperCase().trim();
        String[] letras = {"T", "R", "W", "A", "G", "M", "Y", "F", "P", "D", "X", "B", "N", "J", "Z", "S", "Q", "V", "H", "L", "C", "K", "E"};

        if (dni.length() != 9) {
            System.out.println("Dni invalido");
            return;
        }

        for (int i = 0; i < 8; i++) {
            if (!Character.isDigit(dni.charAt(i))) {
                System.out.println("Dni invalido");
                return;
            }
        }

        int numeros = Integer.parseInt(dni.substring(0, 8));
        int resto = numeros % 23;

        if (dni.substring(8).equals(letras[resto])) {
            System.out.println("Dni valido");
        } else {
            System.out.println("Dni invalido, el valido es " + dni.substring(0,8) + letras[resto]);
        }
    }
}
