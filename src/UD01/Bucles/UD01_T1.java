package UD01.Bucles;

public class UD01_T1 {
    public static void main(String[] args) {
        System.out.println("Calculando multiplos de 5 con for...");
        for (int i = 0; i < 101; i++) {
            if (i % 5 == 0) {
                System.out.println("-" + i);
            }
        }
    }
}
