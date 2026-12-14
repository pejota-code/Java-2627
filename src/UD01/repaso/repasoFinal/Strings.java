package UD01.repaso.repasoFinal;

import java.util.Locale;
import java.util.Scanner;

public class Strings {
    static Scanner sc = new Scanner(System.in);

    static void main() {
        // leerVocales();
        //palindromo();
        //cifradoCesar();
        //acronimo();
        nPalabras1();
    }

    static void leerVocales() {
        System.out.println("Introduce una cadena de texto:");
        String cadena = sc.nextLine().trim().toLowerCase();

        int cantA = 0, cantE = 0, cantI = 0, cantO = 0, cantU = 0;

        for (int i = 0; i < cadena.length(); i++) {
            if (cadena.charAt(i) == 'a') {
                cantA++;
            } else if (cadena.charAt(i) == 'e') {
                cantE++;
            } else if (cadena.charAt(i) == 'i') {
                cantI++;
            } else if (cadena.charAt(i) == 'o') {
                cantO++;
            } else if (cadena.charAt(i) == 'u') {
                cantU++;
            }
        }

        System.out.println("N aes: " + cantA);
        System.out.println("N ees: " + cantE);
        System.out.println("N ies: " + cantI);
        System.out.println("N oes: " + cantO);
        System.out.println("N ues: " + cantU);

    }

    static void palindromo() {
        System.out.println("Introduce una palabra");
        String palabra = sc.nextLine().toLowerCase().replace(" ", "");
        String reves = "";
        for (int i = palabra.length() - 1; i >= 0; i--) {
            reves += palabra.charAt(i);
        }

        if (palabra.equalsIgnoreCase(reves)) {
            System.out.println("Es palindromo");
        } else
            System.out.println("No es palindromo");

    }

    static void cifradoCesar() {
        char[] abecedario = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N',
                'Ñ', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z'};

        System.out.print("Introduzca la clave que quiere cifrar: ");
        String clave = sc.nextLine().toUpperCase().trim();

        String claveCifrada = "";

        System.out.print("Introduzca el desplazamiento: ");
        int desplazamiento = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < clave.length(); i++) {
            char letra = clave.charAt(i);
            for (int j = 0; j < abecedario.length; j++) {
                if (abecedario[j] == letra) {
                    claveCifrada += abecedario[(j + desplazamiento) % abecedario.length];
                }
            }
        }
        System.out.println("Resultado: " + claveCifrada);
    }

    static void acronimo() {
        System.out.println("Introduce el nombre de una organicación");
        String nombre = sc.nextLine().toUpperCase().trim();

        String[] separado = nombre.split(" ");
        StringBuilder acronimo = new StringBuilder();
        for (int i = 0; i < separado.length; i++) {
            if (separado[i].length() > 3) {
                acronimo.append(separado[i].charAt(0));
            }
        }

        System.out.println("Resultado: " + acronimo.toString());
    }

    static void nPalabras1() {
        String cadena = "";
        do {
            System.out.print("Introduzca la cadena de texto: ");
            cadena = sc.nextLine().trim();

            if (cadena.isEmpty()) {
                System.out.println("\nLa cadena no puede estar vacia, intente de nuevo");
            }
        } while (cadena.isEmpty());

        int contador = 1;
        for (int i = 0; i < cadena.length(); i++) {
            if (cadena.charAt(i) == ' ' && cadena.charAt(i - 1) != ' ') {
                contador++;
            }
        }
        System.out.println("Hay " + contador + " palabras");
    }

    static void nPalabras2() {
        String cadena = "";
        do {
            System.out.print("Introduzca la cadena de texto: ");
            cadena = sc.nextLine().trim();

            if (cadena.isEmpty()) {
                System.out.println("\nLa cadena no puede estar vacia, intente de nuevo");
            }
        } while (cadena.isEmpty());

        String[] separado = cadena.split(" ");
        int cantPalabras= separado.length;

        for (int i = 0; i < separado.length; i++) {
            if (separado[i].isEmpty()){
                cantPalabras--;
            }
        }
        System.out.println("Hay " + cantPalabras + " palabras");
    }
}
