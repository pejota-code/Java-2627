package UD01.String;

import java.util.Scanner;

public class S17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char[] abecedario = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I',
                'J', 'K', 'L', 'M', 'N', 'Ñ', 'O', 'P', 'Q', 'R', 'S',
                'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};
        String cadena;
        do {
            System.out.print("Ingrese la cadena: ");
            cadena = sc.nextLine().strip().toUpperCase();

            if (cadena.isEmpty()) {
                System.out.println("La cadena esta vacia.");
            }
        } while (cadena.isEmpty());


        System.out.println("Letras faltantes: ");
        for (int i = 0; i < abecedario.length; i++) {
            if (cadena.indexOf(abecedario[i]) == -1) {
                System.out.println("-"+abecedario[i]);
            }
        }

    }

}
