package UD01.Arrays_I;

public class A14 {
    static void main() {
        int[] arr = new int[55];
        int pos = 0;
        for (int i = 1; i <= 10; i++) {
            for (int j = 0; j < i; j++) {
                arr[pos] = i;
                pos++;
            }
        }
        for (int i : arr) {
            System.out.print(i + "\t");
        }
    }
}
