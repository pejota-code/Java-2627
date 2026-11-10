package UD01.XestorDeTarefasDeMantenementoInformatico;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);

    static void main(String[] args) {
        ArrayList<String> pendientes = new ArrayList<>();
        ArrayList<String> enRevision = new ArrayList<>();
        ArrayList<String> completadas = new ArrayList<>();;
        int opcion;

        do {
            opcion = mostrarMenu();

            switch (opcion) {
                case 1:
                    engadirTarefa(pendientes);
                    break;
                case 2:
                    revisarTarefa(pendientes, enRevision);
                    break;

                case 0:
                    System.out.println("Saliendo...");
                    break;

            }
        } while (opcion != 0);
    }


    static int mostrarMenu() {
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
        int opcion = sc.nextInt();
        sc.nextLine();
        return opcion;
    }

    static void engadirTarefa(ArrayList<String> pendientes) {
        System.out.print("Indique la tarea a añadir: ");
        String titulo = sc.nextLine();
        System.out.print("\nNombre de solicitante: ");
        String nombre = sc.nextLine();
        if (titulo.length() == 0 || nombre.length() == 0) {
            System.out.println("\nLa descripción y el solicitante no pueden estar vacíos.");
            return;
        }
        titulo = titulo.substring(0, 1).toUpperCase() + titulo.substring(1).toLowerCase();
        nombre = CamelCase(nombre);
        String estado = "PENDIENTE";
        String responsable = "nadie";
        String tarefa = titulo + " | Solicitada por: " + nombre + " | Estado: " + estado + " | Responsable: " + responsable;
        pendientes.add(tarefa);
        System.out.println("\nTarea añadida con éxito.");
    }

    static void revisarTarefa(ArrayList<String> pendientes, ArrayList<String> enRevision){
        for (int i = 0; i < pendientes.size(); i++) {
            System.out.println(i + ". " + pendientes.get(i));
        }

        System.out.println("Qué tarea quiere revisar?: ");
        int numero= sc.nextInt();
        sc.nextLine();
        if (numero <0 || numero > pendientes.size()){
            System.out.println("La tarea no existe");
            return;
        }

        System.out.print("Indique su nombre: ");
        String nombre = sc.nextLine();
    }

    static String CamelCase(String texto) {
        String[] nome = texto.split(" ");
        StringBuilder resultado = new StringBuilder();
        for (int i = 0; i < nome.length; i++) {
            nome[i] = nome[i].substring(0, 1).toUpperCase() + nome[i].substring(1).toLowerCase();
            resultado.append(nome[i]).append(" ");
        }

        return resultado.toString().trim();
    }
}
