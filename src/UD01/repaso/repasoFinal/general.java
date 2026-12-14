package UD01.repaso.repasoFinal;

import java.util.Scanner;

public class general {
    static Scanner sc = new Scanner(System.in);

    static void main() {
        //maximaCantidad();
        cestaCompra();
    }

    static void maximaCantidad() {
        String[] produtos = {"Pan", "Leite", "Iogures", "Aceite"};
        int[] cantidades = {0, 2, 4, 4};

        int maximo = 0;

        for (int i = 0; i < cantidades.length; i++) {
            if (cantidades[i] > maximo) {
                maximo = cantidades[i];
            }
        }

        System.out.println("Productos con mas unidades:");
        for (int i = 0; i < cantidades.length; i++) {
            if (cantidades[i] == maximo) {
                System.out.println("\t" + produtos[i] + ": " + maximo + " unidades");
            }
        }
    }

    static void cestaCompra() {
        String[] produtos = {"Pan", "Leite", "Iogures", "Aceite"};
        int[] cantidades = {0, 2, 3, 4};
        double[] prezos = {1.05, 1.12, 0.35, 7.50};
        String nome = "";

        System.out.println("Lista de la compra...");
        double carrito = 0;
        do {
            for (int i = 0; i < produtos.length; i++) {
                System.out.println("\t" + produtos[i] + " - " + cantidades[i] + " uds - " + prezos[i] + "€");
            }
            System.out.print("Introduzca nombre del producto: ");
            nome = sc.nextLine();

            if (!nome.equalsIgnoreCase("FIN")) {
                int i = 0;

                while (i < produtos.length && !produtos[i].equalsIgnoreCase(nome)) {
                    i++;
                }

                if (i < produtos.length) {
                    if (cantidades[i] == 0) {
                        System.out.println("No hay stock disponible.");
                    } else {
                        int cantidad;
                        System.out.print("Cantidad: ");
                        cantidad = sc.nextInt();
                        sc.nextLine();
                        if (cantidad < 1 || cantidad > cantidades[i]) {
                            System.out.println("Cantidad no valida...");
                        } else {
                            cantidades[i] -= cantidad;
                            carrito += cantidad * prezos[i];
                        }
                    }
                } else {
                    System.out.println("Producto no encontrado...");
                }
            }
        } while (!nome.equalsIgnoreCase("FIN"));
        System.out.println();
        System.out.printf("Cantidad a pagar: %.2f€%n", carrito);
    }
}
