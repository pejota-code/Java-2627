package UD01.Arrays;

import java.util.Scanner;

public class A12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] meses = {"Enero", "Febrero", "Marzo", "Abril", "Mayo",
                "Junio", "Julio", "Agosto", "Septiembre",
                "Octubre", "Noviembre", "Diciembre"};

        double[] temp = new double[12];

        for (int i = 0; i < temp.length; i++) {
            System.out.println("Introduce la temperatura de " + meses[i] + ":");
            temp[i] = sc.nextDouble();
        }


        System.out.println("Temperaturas durante el año:");
        for (int i = 0; i < temp.length; i++) {
            System.out.print(meses[i] + "\t");

            for (int j = 0; j < temp[i]; j++) {
                System.out.print("*");
            }
            System.out.println(" " + temp[i] + "ºC");
        }
    }
}
