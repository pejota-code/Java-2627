package UD01.Metodos;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class PruebaMetodos {
    static void main() {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
//        //1
//        System.out.println("Introduce un texto");
//        String txt = sc.nextLine();
//        mostrarTextoMayusculas(txt);
//        System.out.println(txt);
//
//        //2
//        System.out.println("Introduce un numero entero");
//        int num = sc.nextInt();
//        sc.nextLine();
//        mostrarValorAbsoluto(num);
//        System.out.println(num);
//
//        //3
//        int[] a = new int[10];
//        rellenarArray(a);
//        System.out.println(Arrays.toString(a));
//
//        //4
//        System.out.println("Introduce un numero entero");
//        int n1 = sc.nextInt();
//        sc.nextLine();
//        System.out.println("Introduce un numero entero");
//        int n2 = sc.nextInt();
//        sc.nextLine();
//        mostrarMayor(n1, n2);
//
//        //5
//        int numeros = 0;
//        do {
//            System.out.println("Introduce un numero entero");
//            numeros = sc.nextInt();
//            sc.nextLine();
//            if (numeros > 10000000 && numeros < 99999999) {
//                System.out.println("El numero debe tener 8 digitos");
//            }
//        } while (numeros > 10000000 && numeros < 99999999);
//        System.out.println("introduce una letra");
//        char letra = sc.nextLine().charAt(0);
//        letra = Character.toUpperCase(letra);
//        mostrarDNI(numeros, letra);
//
//        //6
//        System.out.println("Introduce un texto");
//        String texto = sc.nextLine();
//        System.out.println(convertirPrimeraLetraMayusculas(texto));

//        //7
//        System.out.println("Introduce el primer numero");
//        int n1 = sc.nextInt();
//        System.out.println("Introduce el segundo numero");
//        int n2 = sc.nextInt();
//        if (n1 != n2) {
//            System.out.println(calcularMayor(n1, n2) + " es mayor");
//        } else {
//            System.out.println("Son iguales");
//        }

//        //8
//        System.out.println("Introduzca un numero de 8 digitos");
//        int num = sc.nextInt();
//        sc.nextLine();
//        System.out.println("Introduzca una letra");
//        char letra = sc.nextLine().charAt(0);
//        System.out.println(formarDNI(num, letra));

//        //9
//        System.out.println("Introduce el primer numero");
//        int a = sc.nextInt();
//        System.out.println("Introduce el segundo numero");
//        int b = sc.nextInt();
//        System.out.println("Introduce el tercer numero");
//        int c = sc.nextInt();
//
//        boolean resultado = sonDiferentes(a, b, c);
//        if (resultado) {
//            System.out.println("Son diferentes");
//        } else {
//            System.out.println("Hay alguno repetido");
//        }

        //10
        int [] a = new int[10];
        for (int i = 0; i < a.length; i++) {
            a[i] = rand.nextInt(100);
        }
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
        System.out.println("El numero mayor del array es "+ buscarMayor(a));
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
        } else if (x == y) {
            System.out.println("Son iguales");
        } else {
            System.out.println(y + " es mayor");
        }
    }

    static void mostrarDNI(int parteNum, char letra) {
        StringBuilder dni = new StringBuilder();
        dni.append(parteNum).append(letra);
        System.out.println(dni);
    }

    static String convertirPrimeraLetraMayusculas(String texto) {
        String t2 = texto.substring(0, 1).toUpperCase() + texto.substring(1).toLowerCase();

        return t2;
    }

    static int calcularMayor(int x, int y) {
        int mayor = 0;
        if (x > y) {
            mayor = x;
        } else {
            mayor = y;
        }
        return mayor;
    }

    public static String formarDNI(int parteNumerica, char letra) {
        Random rand = new Random();
        String dni = String.valueOf(parteNumerica);
        if (dni.length() < 8) {
            do {
                int numero = rand.nextInt(10000000, 99999999) ;
                dni = String.valueOf(numero);
            } while (dni.length() < 8);
        }
        if (dni.length() > 8) {
            dni = dni.substring(0, 8);
        }
        dni = dni + "-" + Character.toUpperCase(letra);
        return dni;
    }

    public static boolean sonDiferentes(int x, int y, int z){
        if (x != y && x != z && y != z) {
            return true;
        }
        return false;
    }

    public static int buscarMayor(int[] array){
        int mayor=0;
        for (int i = 0; i<array.length; i++){
            if (array[i]>mayor){
                mayor = array[i];
            }
        }
        return mayor;
    }



}
