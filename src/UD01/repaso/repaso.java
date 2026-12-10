package UD01.repaso;

import java.util.Scanner;

public class repaso {
    static void main() {
        //ejercicio1();
        //ejercicio2();
        //ejercicio3();
        //ejercicio4();
        //ProductosMaisUnidades();
        //ActualizarProdutos();
        //CestaCompra();
        Clientes();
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
//        boolean encontrado = false;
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

        String nomeProducto;

        System.out.println("Lista de la compra...");
        double carrito = 0;
        do {
            System.out.print("Nome do produto (FIN para rematar): ");
            nomeProducto = sc.nextLine();
            if (!nomeProducto.equalsIgnoreCase("FIN")) {
                int i = 0;
                while (i < produtos.length && !produtos[i].equalsIgnoreCase(nomeProducto)) {
                    i++;
                }

                if (i < produtos.length) {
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
                        carrito += cantidad * prezos[i];
                    }
                } else {
                    System.out.println("Producto no encontrado...");
                }
            }
        } while (!nomeProducto.equalsIgnoreCase("FIN"));
        System.out.printf("Total a pagar: %.2f€%n", carrito);
    }

    private static void Clientes() {
        String listaClientes = "juan garcía, 1234, juan@gmail.com;" +
                "María pérez, 5678, maria@gmail.com";

        String[][] tablaClientes;

        String[] clientes = listaClientes.split(";");

        tablaClientes = new String[clientes.length][3];
        for (int i = 0; i < tablaClientes.length; i++) {
            String[] datos = clientes[i].split(",");
            for (int j = 0; j < tablaClientes[i].length; j++) {
                tablaClientes[i][j] = datos[j].trim();
            }
            tablaClientes[i][0] = tablaClientes[i][0].toUpperCase();
            tablaClientes[i][2] = tablaClientes[i][2].toLowerCase();
        }

        System.out.println("Analizando lista de clientes...");
        System.out.println("Lista de clientes creada:\n");
        for (int i = 0; i < tablaClientes.length; i++) {
            System.out.println("Nome: " + tablaClientes[i][0]
                    + "  Identificador: " + tablaClientes[i][1]
                    + "  Email: " + tablaClientes[i][2]);
        }
    }
}

