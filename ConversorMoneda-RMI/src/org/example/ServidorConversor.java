package org.example; // Si no usas paquete, borra esta línea

import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.rmi.server.UnicastRemoteObject;

public class ServidorConversor extends UnicastRemoteObject implements Conversor {

    // MEJORA: Definimos las tasas de cambio como constantes.
    // Esto hace el código más profesional y fácil de mantener.
    private final float TASA_LIBRAS_A_EUROS = 1.17f;
    private final float TASA_EUROS_A_LIBRAS = 0.85f;
    private final float TASA_DOLARES_A_EUROS = 0.92f;
    private final float TASA_EUROS_A_DOLARES = 1.09f;

    // Constructor obligatorio
    public ServidorConversor() throws RemoteException {
        super();
    }

    // Implementación de los métodos usando las constantes
    @Override
    public float librasEuros(float cantidad) throws RemoteException {
        return cantidad * TASA_LIBRAS_A_EUROS;
    }

    @Override
    public float eurosLibras(float cantidad) throws RemoteException {
        return cantidad * TASA_EUROS_A_LIBRAS;
    }

    @Override
    public float dolaresEuros(float cantidad) throws RemoteException {
        return cantidad * TASA_DOLARES_A_EUROS;
    }

    @Override
    public float eurosDolares(float cantidad) throws RemoteException {
        return cantidad * TASA_EUROS_A_DOLARES;
    }

    public static void main(String[] args) {
        try {
            // 1. Crear el registro (el listín telefónico) en el puerto 7777
            Registry registro = LocateRegistry.createRegistry(7777);

            // 2. Crear la instancia del servidor
            ServidorConversor servidor = new ServidorConversor();

            // 3. Inscribir el servicio con un nombre
            registro.rebind("ObjetoConversor", servidor);

            System.out.println("Servidor de Conversión LISTO en el puerto 7777.");

        } catch (RemoteException e) {
            System.err.println("Error en el servidor: " + e.getMessage());
            e.printStackTrace();
        }
    }
}