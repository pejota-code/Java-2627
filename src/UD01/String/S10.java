package UD01.String;

import java.util.Scanner;

public class S10 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        int cantLet=0;
        int cantNum=0;

        System.out.println("Introduce cadena de texto:");
        String cadena = sc.nextLine();

        for (int i = 0; i < cadena.length(); i++) {
            if (Character.isLetter(cadena.charAt(i))) {
                cantLet++;
            } else if (Character.isDigit(cadena.charAt(i))) {
                cantNum++;
            }
        }

        System.out.println("Cantidad de letras: " + cantLet);
        System.out.println("Cantidad de numeros: " + cantNum);
    }
}
