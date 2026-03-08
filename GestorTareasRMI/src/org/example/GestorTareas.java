package org.example;

import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.List;

public interface GestorTareas extends Remote {

    // Crea tarea y la devuelve  para confirmar ID
    Tarea crearTarea(String descripcion) throws RemoteException;

    // Devuelve la lista completa
    List<Tarea> listarTareas() throws RemoteException;

    // Marca completada por ID. Devuelve true si la encontró
    boolean marcarComoCompletada(int idTarea) throws RemoteException;

    // Borra todo
    void eliminarTodas() throws RemoteException;
}