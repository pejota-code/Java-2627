package UD01.Arrays_I;

import java.util.Random;

public class A15Naux {
    static void main() {
        Random rand = new Random();
        int[] arr = new int[20];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = rand.nextInt(101);
        }

        int pos = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                int temp = arr[i];
                arr[i] = arr[pos];
                arr[pos] = temp;
                pos++;
            }
        }

        for (int i : arr) {
            System.out.print(i + "\t");
        }
    }
}
