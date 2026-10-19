package UD01.String;

import java.util.Scanner;

public class S1 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String texto;
        System.out.println("Introduce una cadena de texto: ");
        texto = sc.nextLine();

        for (int i = 0; i < texto.length(); i++) {
            System.out.println(texto.charAt(i));
        }
    }
}
