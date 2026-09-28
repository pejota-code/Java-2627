package UD01.Bucles;

public class UD01_T2 {
    public static void main(String[] args) {
        int i = 0;
        System.out.println("Calculando multiplos de 5 con while...");
        while (i < 101) {
            if (i % 5 == 0) {
                System.out.println("-" + i);
            }
            i++;
        }
    }
}
