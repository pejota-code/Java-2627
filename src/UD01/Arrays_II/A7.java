package UD01.Arrays_II;

import java.util.Random;
import java.util.Scanner;

public class A7 {
    static void main() {
        Random aleatorio = new Random();
        Scanner sc = new Scanner(System.in);
        System.out.println("Cuantos trabajadores hay?");
        int n = sc.nextInt();

        int[][] datos = new int[n][2];

        for (int i = 0; i < n; i++) {
            System.out.println("Persona " + (i + 1) + ":");
            int genero;
            do {
                System.out.print("Introduce genero (0 para hombre, 1 para mujer): ");
                genero = aleatorio.nextInt(0, 2);
                System.out.println(genero);
            } while (genero != 0 && genero != 1);
            datos[i][0] = genero;

            System.out.print("Sueldo: ");
            datos[i][1] = aleatorio.nextInt(1000, 2000);
            System.out.println(datos[i][1]);
        }

        int sumaH = 0;
        int sumaM = 0;
        int numH = 0;
        int numM = 0;

        for (int i = 0; i < n; i++) {
            if (datos[i][0] == 0) {
                sumaH += datos[i][1];
                numH++;
            } else {
                sumaM += datos[i][1];
                numM++;
            }
        }
        System.out.println("\nResultados:");
        if (numH > 0) {
            System.out.println("Sueldo medio de hombres: "+ sumaH / numH);
        } else {
            System.out.println("No hay varones registrados.");
        }
        if (numM > 0) {
            System.out.println("Sueldo medio de mujeres:"+ sumaM / numM);
        } else {
            System.out.println("No hay mujeres registradas.");
        }
    }
}
