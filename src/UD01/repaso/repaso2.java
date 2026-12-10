package UD01.repaso;

import java.util.Random;
import java.util.Scanner;

public class repaso2 {
    static Scanner sc = new Scanner(System.in);
    static void main() {
        //validarContrasinal();
        //ahorcado();
    }

    private static void validarContrasinal() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce tu nombre completo: ");
        String nome = sc.nextLine();
        String contrasinal;
        boolean valida;
        do {
            System.out.print("\nIntroduce la contraseña: ");
            contrasinal = sc.nextLine();

            valida = true;
            boolean hayMayuscula = false;
            boolean hayMinuscula = false;
            boolean hayDigito = false;
            boolean hayEspacio = false;

            for (int i = 0; i < contrasinal.length(); i++) {
                char c = contrasinal.charAt(i);

                if (Character.isUpperCase(c)) {
                    hayMayuscula = true;
                }
                if (Character.isLowerCase(c)) {
                    hayMinuscula = true;
                }
                if (Character.isDigit(c)) {
                    hayDigito = true;
                }
                if (c == ' ') {
                    hayEspacio = true;
                }
            }

            if (contrasinal.length() < 8 || !hayMayuscula || !hayMinuscula || !hayDigito || hayEspacio) {
                valida = false;
                System.out.println("Contraseña no válida:");
            }
            if (contrasinal.length() < 8) {
                System.out.println("- Debe tener por lo menos 8 caracteres.");
            }
            if (!hayMayuscula) {
                System.out.println("- Debe contener por lo menos una letra mayúscula.");
            }
            if (!hayMinuscula) {
                System.out.println("- Debe contener por lo menos una letra minúscula.");
            }
            if (!hayDigito) {
                System.out.println("- Debe contener por lo menos un dígito.");
            }
            if (hayEspacio) {
                System.out.println("- No puede contener espacios en blanco.");
            }

        } while (!valida);
        if (valida) {
            System.out.println("\nContraseña valida!");
            System.out.println("Nombre complero: " + nome);
            System.out.println("Identificador generado: " + contrasinal);
        }
    }

    private static void ahorcado() {
        String[] palabra = {"ORDENADOR", "PROGRAMACION", "ALGORITMO", "VARIABLE", "BUCLE"};
        Random rand = new Random();
        int vidas = 6;
        boolean resuelto = false;
        String palabraSeleccionada = palabra[rand.nextInt(5)];
        System.out.println("Comienza el juego del ahorcado!");
        char[] progreso = new char[palabraSeleccionada.length()];
        for (int i = 0; i < progreso.length; i++) {
            progreso[i] = '_';
        }
        do {
            System.out.print("\nPalabra: ");
            for (int i = 0; i < progreso.length; i++) {
                System.out.print(progreso[i] + " ");
            }
            System.out.println();
            System.out.println("Vidas restantes: " + vidas);

            System.out.print("\nIntroduce una letra: ");
            char letra = Character.toUpperCase(sc.next().charAt(0));
            boolean acertada = false;
            for (int i = 0; i < palabraSeleccionada.length(); i++) {
                if (palabraSeleccionada.charAt(i) == letra) {
                    progreso[i] = letra;
                    acertada = true;
                }
            }
            if (acertada) {
                System.out.println("La letra " + letra + " aparece en la palabra.");
            } else {
                vidas--;
                System.out.println("La letra " + letra + " no aparece en la palabra.");
            }
            resuelto = true;
            for (int i = 0; i < progreso.length; i++) {
                if (progreso[i] == '_') {
                    resuelto = false;
                }
            }
        } while (!resuelto && vidas > 0);
        if (resuelto) {
            System.out.println("Enhorabuena! Descubriste la palabra.");
            System.out.println("Vitoria!");
        } else {
            System.out.println("Derrota! La palabra era: " + palabraSeleccionada);
        }
    }


}
