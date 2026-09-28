package UD01.Arrays;

import java.util.Random;

public class A9 {
    public static void main(String[] args) {
        Random rand = new Random();
        int[] numeros = new int[19];
        int[] cuadrados = new int[19];
        int[] cubos = new int[19];

        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = rand.nextInt(101);
            cuadrados[i] = numeros[i] * numeros[i];
            cubos[i] = numeros[i] * numeros[i] * numeros[i];
        }

        System.out.println("Numero\tCuadrado\tCubo");
        for (int i = 0; i < numeros.length; i++) {
            System.out.println(numeros[i] + "\t" + cuadrados[i] + "\t\t" + cubos[i]);
        }
    }
}
