package UD01.String;

import java.util.Scanner;

public class S18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String cadena;
        do {
            System.out.print("Ingrese la cadena: ");
            cadena = sc.nextLine().strip().toUpperCase().replace(" ", "");

            if (cadena.isEmpty()) {
                System.out.println("La cadena esta vacia.");
            }
        } while (cadena.isEmpty());
        char[] abecedario = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I',
                'J', 'K', 'L', 'M', 'N', 'Ñ', 'O', 'P', 'Q', 'R', 'S',
                'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};
        System.out.println("Introduzca el desplazamiento deseado");
        int desplazamiento = sc.nextInt();

        StringBuilder resultado = new StringBuilder();
        for (int i = 0; i < cadena.length(); i++) {
            char letra = cadena.charAt(i);
            for (int j = 0; j < abecedario.length; j++) {
                if (abecedario[j] == letra) {
                    resultado.append(abecedario[(j + desplazamiento) % abecedario.length]);
                }
            }
        }
        System.out.println(resultado.toString());
    }

}
