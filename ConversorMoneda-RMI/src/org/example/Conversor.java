package org.example;

import java.rmi.Remote;
import java.rmi.RemoteException;

public interface Conversor extends Remote {
    // Definimos los métodos que se podrán invocar remotamente
    // IMPORTANTE: Todos deben lanzar RemoteException
    float librasEuros(float cantidad) throws RemoteException;
    float eurosLibras(float cantidad) throws RemoteException;
    float dolaresEuros(float cantidad) throws RemoteException;
    float eurosDolares(float cantidad) throws RemoteException;
}