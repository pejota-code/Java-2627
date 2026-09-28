package UD01.Bucles;

import java.util.Scanner;

public class UD01_T15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce la primera hora...");
        System.out.print("Día (1-7):");
        int d1 = sc.nextInt();
        while (d1 < 1 || d1 > 7) {
            System.out.println("Error, intente de nuevo");
            System.out.println("Dia (1-7)");
            d1 = sc.nextInt();
        }
        System.out.print("Hora: (0-23):");
        int h1 = sc.nextInt();
        while (h1 < 0 || h1 > 23) {
            System.out.println("Error, intente de nuevo");
            System.out.println("Hora (0-23)");
            h1 = sc.nextInt();
        }

        System.out.println("Introduce la segunda hora...");
        System.out.println("Dia (1-7):");
        int d2 = sc.nextInt();
        while (d2 < 1 || d2 > 7) {
            System.out.println("Error, intente de nuevo");
            System.out.println("Dia (1-7)");
            d2 = sc.nextInt();
        }
        System.out.print("Hora: (0-23):");
        int h2 = sc.nextInt();
        while (h2 < 0 || h2 > 23) {
            System.out.println("Error, intente de nuevo");
            System.out.println("Hora (0-23)");
            h2 = sc.nextInt();
        }
        int horasTranscurridas = (d2 - d1) * 24 + h2 - h1;

        if (horasTranscurridas <= 0) {
            System.out.println("Error: el segundo momento debe ser posterior al primero");
        } else {
            System.out.println("Horas transcurridas = " + horasTranscurridas);
        }
    }

}
