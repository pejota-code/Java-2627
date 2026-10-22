package UD01.String;

import java.util.Scanner;

public class S13 {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce un nombre");
        String name = sc.nextLine();
        System.out.println("Introduce primer apellido");
        String a1 = sc.nextLine();
        System.out.println("Introduce segundo apellido");
        String a2 = sc.nextLine();


        String[] n = name.split(" ");
        String[] ap1 = a1.split(" ");
        String[] ap2 = a2.split(" ");
        StringBuilder nombreCompleto = new StringBuilder();

        for (int i = 0; i < n.length; i++) {
            n[i] = n[i].substring(0, 1).toUpperCase() + n[i].substring(1);
            nombreCompleto.append(n[i]).append(" ");
        }
        for (int i = 0; i < ap1.length; i++) {
            ap1[i] = ap1[i].substring(0, 1).toUpperCase() + ap1[i].substring(1);
            nombreCompleto.append(ap1[i]).append(" ");
        }
        for (int i = 0; i < ap2.length; i++) {
            ap2[i] = ap2[i].substring(0, 1).toUpperCase() + ap2[i].substring(1);
            nombreCompleto.append(ap2[i]).append(" ");
        }

        System.out.println(nombreCompleto.toString().trim());
    }
}
