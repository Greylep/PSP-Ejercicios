package org.example;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.List;
import java.util.Scanner;

public class ClienteTareas {
    public static void main(String[] args) {
        try {
            // Conectar al registro (Puerto 1099)
            Registry registry = LocateRegistry.getRegistry("127.0.0.1", 1099);
            GestorTareas gestor = (GestorTareas) registry.lookup("GestorTareasService");

            Scanner sc = new Scanner(System.in);
            int opcion = 0;

            System.out.println("Conectado al Gestor de Tareas Distribuido");

            while (opcion != 5) {
                System.out.println("\n=== GESTOR DE TAREAS ===");
                System.out.println("1. Crear nueva tarea");
                System.out.println("2. Listar todas las tareas");
                System.out.println("3. Marcar tarea como completada");
                System.out.println("4. Eliminar todas las tareas");
                System.out.println("5. Salir");
                System.out.print("Seleccione una opción: ");

                opcion = sc.nextInt();
                sc.nextLine(); // Limpiar el buffer del intro

                switch (opcion) {
                    case 1:
                        System.out.print("Ingrese descripción de la tarea: ");
                        String desc = sc.nextLine();
                        Tarea t = gestor.crearTarea(desc);
                        System.out.println(">> Tarea creada: " + t);
                        break;

                    case 2:
                        List<Tarea> lista = gestor.listarTareas();
                        System.out.println("\n--- LISTA DE TAREAS ---");
                        if (lista.isEmpty()) {
                            System.out.println("(No hay tareas registradas)");
                        } else {
                            for (Tarea tarea : lista) {
                                System.out.println(tarea); // Usa el toString() de Tarea
                            }
                        }
                        break;

                    case 3:
                        System.out.print("Ingrese ID de la tarea a completar: ");
                        int id = sc.nextInt();
                        boolean exito = gestor.marcarComoCompletada(id);
                        if (exito) {
                            System.out.println(">> Tarea " + id + " marcada como completada.");
                        } else {
                            System.out.println(">> ERROR: No se encontró tarea con ID " + id);
                        }
                        break;

                    case 4:
                        System.out.print("¿Seguro de borrar todo? (S/N): ");
                        String confirm = sc.nextLine();
                        if (confirm.equalsIgnoreCase("S")) {
                            gestor.eliminarTodas();
                            System.out.println(">> Todas las tareas han sido eliminadas.");
                        }
                        break;

                    case 5:
                        System.out.println("Saliendo...");
                        break;

                    default:
                        System.out.println("Opción no válida.");
                }
            }

        } catch (Exception e) {
            System.err.println("Error cliente: " + e.getMessage());
            e.printStackTrace();
        }
    }
}