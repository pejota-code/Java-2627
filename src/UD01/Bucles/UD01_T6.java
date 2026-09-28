package UD01.Bucles;

import java.util.Scanner;

public class UD01_T6 {
    public static void main(String[] args) {
        int numerador;
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un número para mostrar su tabla de multiplicar");
        numerador = sc.nextInt();

        for (int i = 0; i < 11; i++) {
            System.out.println(numerador+" x "+i+" = "+(numerador*i));
        }
    }
}
