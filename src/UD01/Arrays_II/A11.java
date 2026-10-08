package UD01.Arrays_II;

import java.util.Random;
import java.util.Scanner;

public class A11 {

    static void mostrarTablero(char[][] tablero) {
        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[i].length; j++) {
                System.out.print(tablero[i][j] + "|");
            }
            System.out.println();
        }
    }

    static void main() {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        char[][] tablero = new char[3][3];

        for (int i = 0; i < tablero.length; i++) {
            for (int j = 0; j < tablero[i].length; j++) {
                tablero[i][j] = ' ';
            }
        }
        mostrarTablero(tablero);

        char turno = 'X';
        boolean ganador = false;
        for (int i = 0; i < 9 && !ganador; i++) {
            System.out.println("Turno de jugador " + turno);

            int fila;
            int columna;

            do {
                System.out.print("Fila (1-3): ");
                fila = sc.nextInt() - 1;
                System.out.print("Columna (1-3): ");
                columna = sc.nextInt() - 1;

                if (fila < 0 || fila > 2 || columna < 0 || columna > 2
                        || tablero[fila][columna] != ' ') {
                    System.out.println("Jugada no válida, repite.");
                }
            } while (fila < 0 || fila > 2 || columna < 0 || columna > 2
                    || tablero[fila][columna] != ' ');

            tablero[fila][columna] = turno;
            mostrarTablero(tablero);

            for (int j = 0; j < 3; j++) {
                if (tablero[j][0] == turno && tablero[j][1] == turno && tablero[j][2] == turno) {
                    ganador = true;
                }
                if (tablero[0][j] == turno && tablero[1][j] == turno && tablero[2][j] == turno) {
                    ganador = true;
                }
            }
            if (tablero[0][0] == turno && tablero[1][1] == turno && tablero[2][2] == turno) {
                ganador = true;
            }
            if (tablero[0][2] == turno && tablero[1][1] == turno && tablero[2][0] == turno) {
                ganador = true;
            }

            if (!ganador) {
                if (turno == 'X') {
                    turno = 'O';
                } else {
                    turno = 'X';
                }
            }
        }
        if (ganador) {
            System.out.println("Gana jugador" + turno);
        } else {
            System.out.println("Empate");
        }
    }
}
