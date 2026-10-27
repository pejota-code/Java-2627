package UD01.Metodos;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class PruebaMetodos {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce un texto");
        String txt = sc.nextLine();
        mostrarTextoMayusculas(txt);
        System.out.println(txt);

        System.out.println("Introduce un numero entero");
        int num = sc.nextInt();
        mostrarValorAbsoluto(num);
        System.out.println(num);

        int[] a = new int[10];
        rellenarArray(a);
        System.out.println(Arrays.toString(a));

        System.out.println("Introduce un numero entero");
        int n1 = sc.nextInt();
        System.out.println("Introduce un numero entero");
        int n2 = sc.nextInt();
        mostrarMayor(n1, n2);

        int numeros=0;
        do {
            System.out.println("Introduce un numero entero");
            numeros=sc.nextInt();
            if(numeros > 10000000 && numeros<99999999){
                System.out.println("El numero debe tener 8 digitos");
            }
        }while (numeros > 10000000 && numeros<99999999);
        System.out.println("introduce una letra");
        char letra = sc.next().charAt(0);
        letra = Character.toUpperCase(letra);
        mostrarDNI(numeros, letra);
    }

    static void mostrarTextoMayusculas(String texto) {
        texto = texto.toUpperCase();
        System.out.println(texto);
    }

    static void mostrarValorAbsoluto(int numero) {
        if (numero < 0) {
            numero = numero * -1;
        }
        System.out.println(numero);
    }

    static void rellenarArray(int[] array) {
        Random rand = new Random();
        for (int i = 0; i < array.length; i++) {
            array[i] = rand.nextInt(100);
        }

    }

    static void mostrarMayor(int x, int y) {
        if (x > y) {
            System.out.println(x + " es mayor");
        } else {
            System.out.println(y + " es mayor");
        }
    }

    static void mostrarDNI(int parteNum, char letra) {
        StringBuilder dni = new StringBuilder();
        dni.append(parteNum).append(letra);
        System.out.println(dni.toString());
    }

    static String convertirPrimeraLetraMayusculas(String letra) {
        letra = letra.toUpperCase();
    }

}
