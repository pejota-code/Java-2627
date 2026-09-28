package UD01.Bucles;

import java.util.Scanner;

public class UD01_T5 {
    public static void main(String[] args) {
        int clave = 1234;
        int i=4;
        Scanner sc = new Scanner(System.in);
        int psswd=0;
        boolean acertado=false;
        do {
            System.out.print("Bienvenido a la caja fuerte\nIntroduzca contraseña (tiene "+i+" inentos): ");
            psswd = sc.nextInt();
            if (psswd==clave){
                acertado=true;
            } else{
                System.out.println("Incorrecto, intentelo de nuevo.");
                i--;
            }
        }while (!acertado && i!=0);
      if (acertado){
          System.out.println("Has accedido a la caja fuerte");
      } else {
          System.out.println("Has eccedido el número de intentos, la caja ha sido bloqueada");
      }

    }
}
