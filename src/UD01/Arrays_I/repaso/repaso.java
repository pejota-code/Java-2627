package UD01.Arrays_I.repaso;

import java.util.Scanner;

public class repaso {
    static void main() {
        //ejercicio1();
        //ejercicio2();
        //ejercicio3();
        //ejercicio4();
        //ProductosMaisUnidades();
        //ActualizarProdutos();
        CestaCompra();
    }

    private static void ejercicio1() {
        int aforro = 1;
        int cantidadAhorrada = 0;
        for (int i = 0; i < 30; i++) {
            System.out.println("Dia " + (i + 1));
            cantidadAhorrada += aforro;
            aforro++;
            System.out.println(cantidadAhorrada + "€");
        }
    }

    private static void ejercicio2() {
        int juguete = 40;
        int ahorro = 3;
        int i = 1;
        do {
            System.out.println("Semana " + i + ": " + ahorro + "€");
            ahorro += 3;
            i++;
        } while (juguete > ahorro);
        System.out.println("\nTotal ahorrado: " + ahorro + "€");
    }

    private static void ejercicio3() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce el numero de jugadores: ");
        int numJ = sc.nextInt();
        System.out.print("introduce el numero de partidos: ");
        int numP = sc.nextInt();
        int cantGoles = 0;
        System.out.println("introduce el numero de goles de cada jugador...");
        int jugador = 1;
        do {
            for (int i = 0; i < numP; i++) {
                int goles = 0;
                System.out.print("Jugador " + jugador + ", Partido " + (i + 1) + ": ");
                goles = sc.nextInt();
                cantGoles += goles;
            }
            jugador++;
        } while (jugador <= numJ);
        System.out.println("\nTotal de goles: " + cantGoles);
    }

    private static void ejercicio4() {
        Scanner sc = new Scanner(System.in);
        int numero = -1;
        do {
            System.out.print("Introduce un numero (0 para finalizar): ");
            numero = sc.nextInt();
            if (numero < 0) {
                while (numero <= 0) {
                    System.out.print(numero + " ");
                    numero++;
                }
                System.out.println();
            } else if (numero > 0) {
                while (numero >= 0) {
                    System.out.print(numero + " ");
                    numero--;
                }
                System.out.println();
            } else {
                System.out.println("Fin del programa");
            }

        } while (numero != 0);
    }

    private static void ProductosMaisUnidades() {
        String[] produtos = {"Pan", "Leite", "Iogures", "Aceite"};
        int[] cantidades = {0, 2, 4, 4};
        int maximo = 0;
        for (int i = 0; i < cantidades.length; i++) {
            if (cantidades[i] > maximo) {
                maximo = cantidades[i];
            }
        }
        System.out.println("Produtos dos que hai máis unidades...");
        for (int i = 0; i < cantidades.length; i++) {
            if (cantidades[i] == maximo) {
                System.out.println("\t" + produtos[i] + ": " + cantidades[i] + " unidades.");
            }
        }
    }

    private static void ActualizarProdutos() {
        Scanner sc = new Scanner(System.in);
        String[] produtos = {"Pan", "Leite", "Iogures", "Aceite"};
        int[] cantidades = {0, 2, 3, 4};

        System.out.println("Modificacion de stock...");
        System.out.print("Introduzca el nombre de un producto: ");
        String nomeProducto = sc.nextLine();

        boolean encontrado = false;
        int i = 0;

        while (i < produtos.length && !produtos[i].equalsIgnoreCase(nomeProducto)) {
            i++;
        }

        if (i < produtos.length) {
            int cantidad;
            do {
                System.out.print("Introduce la nueva cantidad (0-100): ");
                cantidad = sc.nextInt();
                if (cantidad < 0 || cantidad > 100) {
                    System.out.println("Error, numero invalido, intente de nuevo.");
                } else {
                    cantidades[i] = cantidad;
                    System.out.println("Cantidad modificada...");
                }
            } while (cantidad < 0 || cantidad > 100);
        } else {
            System.out.println("Producto no encontrado");
        }

//        for (int i = 0; i < produtos.length; i++) {
//            if (nomeProducto.equalsIgnoreCase(produtos[i])) {
//                int cantidad;
//                encontrado = true;
//                do {
//                    System.out.print("Introduce la nueva cantidad (0-100): ");
//                    cantidad = sc.nextInt();
//                    if (cantidad < 0 || cantidad > 100) {
//                        System.out.println("Error, numero invalido, intente de nuevo.");
//                    } else {
//                        cantidades[i] = cantidad;
//                        System.out.println("Cantidad modificada...");
//                    }
//                } while (cantidad < 0 || cantidad > 100);
//            }
//        }
//       if (!encontrado){
//           System.out.println("Producto no encontrado");
//       }
    }

    private static void CestaCompra() {
        Scanner sc = new Scanner(System.in);
        String[] produtos = {"Pan", "Leite", "Iogures", "Aceite"};
        int[] cantidades = {0, 2, 3, 4};
        double[] prezos = {1.05, 1.12, 0.35, 7.50};
        int i;

        String nomeProducto;
        boolean encontrado = false;
        System.out.println("Lista de la compra...");
        double carrito = 0;
        do {
            encontrado = false;
            System.out.print("Nome do produto (FIN para rematar): ");
            nomeProducto = sc.nextLine();
            if (!nomeProducto.equalsIgnoreCase("FIN")) {
                for (i = 0; i < produtos.length; i++) {
                    if (nomeProducto.equalsIgnoreCase(produtos[i])) {
                        encontrado = true;
                    }
                }
                if (!encontrado) {
                    System.out.println("Producto no encontrado...");
                }else{
                    if (cantidades[i] == 0) {
                        System.out.println("No hay stock de este producto...");
                    } else {
                        int cantidad;
                        do {
                            System.out.print("Cantidad: ");
                            cantidad = sc.nextInt();
                            sc.nextLine();
                            if (cantidad < 1 || cantidad > cantidades[i]) {
                                System.out.println("Cantidad no valida...");
                            }
                        } while (cantidad < 1 || cantidad > cantidades[i]);
                        cantidades[i] -= cantidad;
                        carrito += (cantidad * prezos[i]);
                    }
                }
            }
        } while (!nomeProducto.equalsIgnoreCase("FIN"));
        System.out.println("\nTotal a pagar: " + carrito + "€"); n
    }
}

