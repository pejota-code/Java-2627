package UD01.Arrays_II.Tesoro;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int fila;
        int columna;
        Tablero tablero = new Tablero();
        System.out.println(tablero);

        boolean terminado = false;
        do {
            do {
                System.out.print("Introduce la fila donde crees que está el tesoro (de 0 a 3): ");
                fila = sc.nextInt();
                if (fila < 0 || fila > 3) {
                    System.out.println("Fallo en la fila introducida, intentelo nuevamente.");
                }
            } while (fila < 0 || fila > 3);
            do {
                System.out.print("Introduce la columna donde crees que está el tesoro (de 0 a 3): ");
                columna = sc.nextInt();
                if (columna < 0 || columna > 3) {
                    System.out.println(" Fallo en la columna introducida, intentelo nuevamente.");
                }
            } while (columna < 0 || columna > 3);

            tablero.rellenarTablero(fila, columna);
            System.out.println(tablero);
            terminado = tablero.leerJugada(fila, columna);
        } while (!terminado);
    }
    
}
