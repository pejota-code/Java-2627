package UD01.Bucles;

import java.util.Scanner;

public class UD01_T8 {
    public static void main(String[] args) {
        int positivos=0, negativos=0;
        int n;
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 11; i++) {
            System.out.println("Introduce un número:");
            n = sc.nextInt();
            if (n>=0){
                positivos++;
            } else {
                negativos++;
            }
        }
        System.out.println("Numeros positivos introducidos: "+positivos);
        System.out.println("Numeros negativos introducidos: "+negativos);
    }
}
