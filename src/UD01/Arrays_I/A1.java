package UD01.Arrays_I;

public class A1 {
    static void main() {
        int[] n = new int[12];
        n[0] = 39;
        n[1] = -2;
        n[4] = 0;
        n[6] = 14;
        n[8] = 5;
        n[9] = 120;

        System.out.print("Índice\t");
        for (int i = 0; i < n.length; i++) {
            System.out.print(i + "\t");
        }
        System.out.println();

        System.out.print("Valor\t");
        for (int e : n) {
            System.out.print(e + "\t");
        }
    }
}
