package UD01.Arrays_I.repaso;

import java.util.Scanner;

public class repaso {
    static void main() {
        //ejercicio1();
        //ejercicio2();
        //ejercicio3();
        //ejercicio4();
        ProductosMaisUnidades();
    }

    private static void ejercicio1() {
        int aforro = 1;
        int cantidadAhorrada = 0;
        for (int i = 0; i < 30; i++) {
            System.out.println("Dia " + (i + 1));
            cantidadAhorrada += aforro;
            aforro++;
            System.out.println(cantidadAhorrada + "€");
        }
    }

    private static void ejercicio2() {
        int juguete = 40;
        int ahorro = 3;
        int i = 1;
        do {
            System.out.println("Semana " + i + ": " + ahorro + "€");
            ahorro += 3;
            i++;
        } while (juguete > ahorro);
        System.out.println("\nTotal ahorrado: " + ahorro + "€");
    }

    private static void ejercicio3() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce el numero de jugadores: ");
        int numJ = sc.nextInt();
        System.out.print("introduce el numero de partidos: ");
        int numP = sc.nextInt();
        int cantGoles = 0;
        System.out.println("introduce el numero de goles de cada jugador...");
        int jugador = 1;
        do {
            for (int i = 0; i < numP; i++) {
                int goles = 0;
                System.out.print("Jugador " + jugador + ", Partido " + (i + 1) + ": ");
                goles = sc.nextInt();
                cantGoles += goles;
            }
            jugador++;
        } while (jugador <= numJ);
        System.out.println("\nTotal de goles: " + cantGoles);
    }

    private static void ejercicio4() {
        Scanner sc = new Scanner(System.in);
        int numero = -1;
        do {
            System.out.print("Introduce un numero (0 para finalizar): ");
            numero = sc.nextInt();
            if (numero < 0) {
                while (numero <= 0) {
                    System.out.print(numero + " ");
                    numero++;
                }
                System.out.println();
            } else if (numero > 0) {
                while (numero >= 0) {
                    System.out.print(numero + " ");
                    numero--;
                }
                System.out.println();
            } else {
                System.out.println("Fin del programa");
            }

        } while (numero != 0);
    }

    private static void ProductosMaisUnidades() {
        String[] produtos = {"Pan", "Leite", "Iogures", "Aceite"};
        int[] cantidades = {0, 2, 4, 4};


    }
}