package UD01.String;

import java.util.Scanner;

public class S11 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Cadena de texto :");
        String texto = sc.nextLine().toLowerCase().replace(" ", "");

        StringBuilder sb = new StringBuilder();
        sb.append(texto).reverse();
        String invertida = sb.toString();

        if (texto.equals(invertida)) {
            System.out.println("Es palindromo");
        } else  {
            System.out.println("No es palindromo");
        }

    }
}
