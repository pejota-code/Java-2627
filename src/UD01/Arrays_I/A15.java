package UD01.Arrays_I;

import java.util.Random;

public class A15 {
    static void main() {
        Random rand = new Random();
        int[]  arr = new int[20];
        int[] pares = new int[20];
        int[] impares = new int[20];
        int numPares = 0;
        int numImpares = 0;

        for (int i = 0; i < arr.length; i++) {
            arr[i] = rand.nextInt(0,101);
        }

        for (int i : arr) {
            if (i % 2 == 0) {
                pares[numPares] = i;
                numPares++;
            } else{
                impares[numImpares] = i;
                numImpares++;
            }
        }

        int pos = 0;
        for (int i = 0; i < numPares; i++) {
            arr[pos] = pares[i];
            pos++;
        }
        for (int i = 0; i < numImpares; i++) {
            arr[pos] = impares[i];
            pos++;
        }

        for (int n : arr) {
            System.out.print(n + "\t");
        }
    }
}
