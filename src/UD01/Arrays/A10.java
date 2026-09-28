package UD01.Arrays;

public class A10 {
    public static void main(String[] args) {
        int[] array = new int[100];
        int[] array2 = new int[100];

        for (int i = 0; i < array.length; i++) {
            array[i] = i + 1;
        }
        for (int i = 0; i < array2.length; i++) {
            array2[i] = array[array.length - 1 - i];
        }

        System.out.println("Array original");
        for (int i : array) {
            System.out.print(i + "\t");
        }
        System.out.println("Array inverso");
        for (int i : array2) {
            System.out.print(i + "\t");
        }
    }
}
