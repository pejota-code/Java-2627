package UD01.XestorDeTarefasDeMantenementoInformatico;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = -1;
        do {
            mostrarMenu();
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    engadirTarefa();
                    break;
                case 2:


                case 0:
                    System.out.println("Saliendo...");
                    break;

            }
        } while (opcion != 0);
    }

    static void mostrarMenu() {
        System.out.println("====XESTOR DE TAREFAS DE MANTEMENTO INFORMATICO====");
        System.out.println("\t1. Engadir nova tarefa.");
        System.out.println("\t2. Revisar tarefa.");
        System.out.println("\t3. Completar tarefa.");
        System.out.println("\t4. Listar tarefas.");
        System.out.println("\t5. Buscar tarefa por descrición.");
        System.out.println("\t6. Filtrar tarefas por usuario.");
        System.out.println("\t7. Resumo.");
        System.out.println("\n\t0. SALIR.");

        System.out.println("\nSelecciona una opcion:");
    }
    static void engadirTarefa() {

    }
}
