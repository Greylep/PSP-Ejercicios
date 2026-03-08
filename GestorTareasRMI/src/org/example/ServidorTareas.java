package org.example;

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;
import java.util.ArrayList;
import java.util.List;

public class ServidorTareas extends UnicastRemoteObject implements GestorTareas {

    // Guardamos los dato en la RAM del servidor
    private List<Tarea> listaTareas;
    private int idCounter;

    public ServidorTareas() throws RemoteException {
        super();
        this.listaTareas = new ArrayList<>();
        this.idCounter = 1; // Empezamos por el ID 1
    }

    @Override
    public Tarea crearTarea(String descripcion) throws RemoteException {
        Tarea nueva = new Tarea(idCounter++, descripcion);
        listaTareas.add(nueva);
        System.out.println("Servidor: Creada tarea ID " + nueva.getId());
        return nueva;
    }

    @Override
    public List<Tarea> listarTareas() throws RemoteException {
        System.out.println("Servidor: Enviando lista de tareas...");
        return listaTareas;
    }

    @Override
    public boolean marcarComoCompletada(int idTarea) throws RemoteException {
        // Buscar tarea por ID
        for (Tarea t : listaTareas) {
            if (t.getId() == idTarea) {
                t.setCompletada(true);
                System.out.println("Servidor: Tarea " + idTarea + " completada.");
                return true; // Encontrada y modificada
            }
        }
        return false; // No se encontró ese ID
    }

    @Override
    public void eliminarTodas() throws RemoteException {
        listaTareas.clear();
        idCounter = 1; // Reiniciamos contador (opcional)
        System.out.println("Servidor: Todas las tareas eliminadas.");
    }

    public static void main(String[] args) {
        try {
            // Puerto por defecto RMI suele ser 1099, usamos ese esta vez
            Registry registry = LocateRegistry.createRegistry(1099);
            registry.rebind("GestorTareasService", new ServidorTareas());

            System.out.println("--- SERVIDOR GESTOR DE TAREAS ACTIVO (Puerto 1099) ---");

        } catch (Exception e) {
            System.err.println("Error servidor: " + e.getMessage());
        }
    }
}