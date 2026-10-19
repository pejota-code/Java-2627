package UD01.String;

import java.util.Scanner;

public class S5 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String cadena;

        System.out.print("Introduce una cadena de texto: ");
        cadena = sc.nextLine();

        StringBuilder cadenaReversa= new StringBuilder();
        cadenaReversa.append(cadena).reverse();

        System.out.println(cadenaReversa);
    }
}
