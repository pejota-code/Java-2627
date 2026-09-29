package UD01.Arrays_I;

import java.util.Scanner;

public class A5 {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String[] diasSemana = {"Lunes", "Martes", "Miercoles", "Jueves", "Viernes", "Sabado", "Domingo"};
        System.out.println("Introduce un numero del 1 al 7");
        int d = sc.nextInt();

        for (int i = 0; i < diasSemana.length; i++) {
            if ((d - 1) == i) {
                System.out.println(diasSemana[i]);
            }
        }

    }
}
