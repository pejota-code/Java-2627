package UD01.Arrays;

public class A2 {
    public static void main(String[] args) {
        char[] x = new char[10];
        x[0] = 'a';
        x[1] = 'x';
        x[4] = '@';
        x[6] = '"';
        x[7] = '+';
        x[8] = 'Q';

        System.out.print("Índice\t");
        for (int i = 0; i < x.length; i++) {
            System.out.print(i + "\t");
        }
        System.out.println();

        System.out.print("Valor\t");
        for (char c : x) {
            System.out.print(c + "\t");
        }
    }
}
