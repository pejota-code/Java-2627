package UD01.repaso;

import java.util.Scanner;

public class reservaCine {
    static Scanner sc = new Scanner(System.in);

    static void main() {
        char[][] sala = new char[5][6];
        for (int i = 0; i < sala.length; i++) {
            for (int j = 0; j < sala[i].length; j++) {
                sala[i][j] = 'L';
            }
        }

        int opcion;
        do {
            opcion = mostrarMenu();

            switch (opcion) {
                case 1:
                    consultaSala(sala);
                    break;
                case 2:
                    reservaButaca(sala);
                    break;
                case 3:
                    reservaGrupo(sala);
                    break;
                case 4:
                    consultaEstadisticas(sala);
                    break;
                case 5:
                    System.out.println("Saliendo...");
                    break;
            }

        } while (opcion != 5);
    }

    static int mostrarMenu() {
        System.out.println("--- Reserva de entradas ---");
        System.out.println("1. Consultar la sala.");
        System.out.println("2. Reservar una butaca.");
        System.out.println("3. Reservar un grupo.");
        System.out.println("4. Consultar estadisticas.");
        System.out.println("5. Salir.");

        System.out.print("\nSelecciona una opcion: ");
        int opcion = sc.nextInt();
        sc.nextLine();
        System.out.println();
        return opcion;
    }

    static void consultaSala(char[][] sala) {
        System.out.print("\t   ");
        for (int i = 0; i < sala[0].length; i++) {
            System.out.print((i + 1) + " ");
        }
        System.out.println();
        for (int i = 0; i < sala.length; i++) {
            System.out.print("Fila " + (i + 1) + " ");
            for (int j = 0; j < sala[i].length; j++) {
                System.out.print(sala[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println();
    }

    static void reservaButaca(char[][] sala) {
        System.out.println("Reservar butaca...");
        int fila, columna;
        boolean reservada = false;
        do {
            System.out.print("\tIntroduce la fila: ");
            fila = sc.nextInt();
            System.out.print("\tIntroduce la columna: ");
            columna = sc.nextInt();

            if (fila < 1 || fila > sala.length) {
                System.out.println("Fila no válida");
            } else if (columna < 1 || columna > sala[0].length) {
                System.out.println("Columna no válida");
            } else if (sala[fila - 1][columna - 1] != 'L') {
                System.out.println("La butaca seleccionada ya está ocupada...");
            } else {
                sala[fila - 1][columna - 1] = 'X';
                reservada = true;
                System.out.println("Butaca reservada correctamente...");
            }

        } while (!reservada);
        sc.nextLine();
    }

    static void reservaGrupo(char[][] sala) {
        System.out.println("Reservar butaca...");
        int fila, personas;
        boolean reservada = false;
        do {
            System.out.print("\tIntroduce la fila: ");
            fila = sc.nextInt();
            System.out.print("\tNúmero de personas: ");
            personas = sc.nextInt();

            if (fila < 1 || fila > sala.length) {
                System.out.println("Fila no válida");
            } else if (personas < 2 || personas > 6) {
                System.out.println("Numero de personas no valido, deben ser entre 2 y 6");
            } else {
                int contador = 0;
                for (int i = 0; i < sala[0].length && !reservada; i++) {
                    if (sala[fila - 1][i] == 'L') {
                        contador++;
                    } else {
                        contador = 0;
                    }
                    if (contador == personas) {
                        for (int j = i - personas + 1; j <= i; j++) {
                            sala[fila - 1][j] = 'X';
                        }
                        reservada = true;
                        System.out.println("Butaca reservada correctamente...");
                    }
                }
                if (!reservada) {
                    System.out.println("La fila no tiene espacio suficiente");
                }
            }

        } while (!reservada);
        sc.nextLine();
    }

    static void consultaEstadisticas(char[][] sala) {
        System.out.println("Estadisticas de la sala...");
        int totalButacas = sala.length * sala[0].length;
        System.out.println("\tTotal de butacas: " + totalButacas);

        int entradasVendidas = 0;
        int butacasLibres = 0;
        for (int i = 0; i < sala.length; i++) {
            for (int j = 0; j < sala[i].length; j++) {
                if (sala[i][j] == 'X') {
                    entradasVendidas++;
                } else {
                    butacasLibres++;
                }
            }
        }
        System.out.println("\tEntradas vendidas: " + entradasVendidas);
        System.out.println("\tButacas libres: " + butacasLibres);

        double porcentaje = entradasVendidas * 100.0 / totalButacas;
        System.out.printf("\tPorcentaje de ocupacion: %.2f%%%n", porcentaje);

        double precio = 7.50;
        System.out.printf("\tPrecio por entrada: %.2f€%n", precio);

        double recaudacion = entradasVendidas * precio;
        System.out.printf("\tRecaudacion total: %.2f€%n", recaudacion);
        System.out.println();
    }
}
