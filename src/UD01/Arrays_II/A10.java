package UD01.Arrays_II;

import java.util.Random;
import java.util.Scanner;

public class A10 {
    static void mostrarMesas(int[] mesas) {
        System.out.print("|Mesa nº |\t");
        for (int i = 0; i < mesas.length; i++) {
            System.out.print((i + 1) + "\t|\t");
        }
        System.out.println();
        System.out.print("|Ocupación|\t");
        for (int m : mesas) {
            System.out.print(m + "\t|\t");
        }
        System.out.println();
    }

    static void main() {
        Random rand = new Random();
        Scanner sc = new Scanner(System.in);

        int[] mesas = new int[10];

        for (int i = 0; i < mesas.length; i++) {
            mesas[i] = rand.nextInt(0, 5);
        }
        mostrarMesas(mesas);

        int comensales = -2;
        do {
            System.out.print("Cuantos son? (-1 para salir): ");
            comensales = sc.nextInt();

            if (comensales == -1) {
                System.out.println("Gracias. Hasta pronto");
            } else if (comensales > 4) {
                System.out.println("Lo siento, no admitimos grupos de " + comensales
                        + ", haga grupos de 4 personas como máximo e intente de nuevo");
            } else {
                int i = 0;
                boolean salir = false;

                while (!salir && i < mesas.length) {
                    if (mesas[i] == 0) {
                        System.out.println("Por favor, sientense en la mesa numero " + (i + 1));
                        mesas[i] = comensales;
                        salir = true;
                    }
                    i++;
                }

                i = 0;
                while (!salir && i < mesas.length) {
                    if (mesas[i] + comensales <= 4) {
                        System.out.println("Tendran que compartir mesa, por favor sientense en la mesa numero " + (i + 1));
                        mesas[i] += comensales;
                        salir = true;
                    }
                    i++;
                }

                if (!salir) {
                    System.out.println("Lo siento, en este momento no queda sitio");
                }
                mostrarMesas(mesas);
                System.out.println();
            }
        } while (comensales != -1);
    }
}
