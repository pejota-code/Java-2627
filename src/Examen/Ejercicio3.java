package Examen;

import java.util.Scanner;

public class Ejercicio3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] meses = {"Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio",
                "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre"};

        int[][] temperaturas = {
                {3, 8, 14},
                {3, 9, 16},
                {5, 12, 19},
                {7, 14, 21},
                {10, 17, 24},
                {13, 21, 28},
                {15, 24, 31},
                {15, 24, 32},
                {12, 20, 27},
                {9, 15, 21},
                {5, 11, 16},
                {3, 8, 14}};

        String mes = "";
        do {
            int i = 0;
            System.out.print("Que mes desea consultar (FIN = salir)? ");
            mes = sc.nextLine();


            while (i < meses.length && !meses[i].equalsIgnoreCase(mes) && !mes.equalsIgnoreCase(meses[i].substring(0, 3))) {
                i++;
            }

            if (i < meses.length) {
                int minimo = temperaturas[i][0];
                int media = temperaturas[i][1];
                int maximo = temperaturas[i][2];

                System.out.println("Temperaturas de " + meses[i] + ": Minima=" + minimo + ", Media=" + media + ", Máxima=" + maximo + "\n");

                do {
                    System.out.print("Nueva temperatura minima: ");
                    temperaturas[i][0] = sc.nextInt();
                    if (temperaturas[i][0] < -15 || temperaturas[i][0] > 50) {
                        System.out.println("Error: temperatura no valida");
                    }
                } while (temperaturas[i][0] < -15 || temperaturas[i][0] > 50);
                do {
                    System.out.print("Nueva temperatura media: ");
                    temperaturas[i][1] = sc.nextInt();
                    if (temperaturas[i][1] < -15 || temperaturas[i][1] > 50) {
                        System.out.println("Error: temperatura no valida");
                    }
                } while (temperaturas[i][1] < -15 || temperaturas[i][1] > 50);
                do {
                    System.out.print("Nueva temperatura máxima: ");
                    temperaturas[i][2] = sc.nextInt();
                    if (temperaturas[i][2] < -15 || temperaturas[i][2] > 50) {
                        System.out.println("Error: temperatura no valida");
                    }
                } while (temperaturas[i][2] < -15 || temperaturas[i][2] > 50);
                System.out.println("\nTemperaturas de " + meses[i] + " modificadas...\n");
                sc.nextLine();
            } else {
                if (mes.equalsIgnoreCase("FIN")) {
                    sc.close();
                } else {
                    System.out.println("Error: mes no valido...");
                }
            }
        } while (!mes.equalsIgnoreCase("FIN"));

    }

}