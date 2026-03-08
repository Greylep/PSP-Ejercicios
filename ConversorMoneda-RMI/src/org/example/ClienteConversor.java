package org.example; // Si no usas paquete, borra esta línea

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Locale; // Importante para el punto decimal
import java.util.Scanner;

public class ClienteConversor {
    public static void main(String[] args) {
        // Usamos try-with-resources para cerrar el Scanner automáticamente (buena práctica)
        try (Scanner sc = new Scanner(System.in)) {

            // MEJORA: Forzamos el uso de punto (.) para decimales (ej: 10.5)
            // Esto evita fallos si tu PC espera comas.
            sc.useLocale(Locale.US);

            // 1. Localizar el registro (IP local y puerto del servidor)
            // Si el servidor está en otro PC, cambia "127.0.0.1" por su IP.
            Registry registro = LocateRegistry.getRegistry("127.0.0.1", 7777);

            // 2. Buscar el objeto y hacer el CASTING a la interfaz
            Conversor stub = (Conversor) registro.lookup("ObjetoConversor");

            System.out.println("--- CONVERSOR DE MONEDAS RMI ---");
            System.out.println("1 - Euros a Libras");
            System.out.println("2 - Libras a Euros");
            System.out.println("3 - Euros a Dólares");
            System.out.println("4 - Dólares a Euros");
            System.out.print("Elige una opción: ");

            int opcion = sc.nextInt();

            System.out.print("Introduce la cantidad (usa punto para decimales, ej: 50.5): ");
            float cantidad = sc.nextFloat();

            float resultado = 0;
            String monedaOrigen = "";
            String monedaDestino = "";

            // Lógica de selección
            switch (opcion) {
                case 1:
                    resultado = stub.eurosLibras(cantidad);
                    monedaOrigen = "Euros"; monedaDestino = "Libras";
                    break;
                case 2:
                    resultado = stub.librasEuros(cantidad);
                    monedaOrigen = "Libras"; monedaDestino = "Euros";
                    break;
                case 3:
                    resultado = stub.eurosDolares(cantidad);
                    monedaOrigen = "Euros"; monedaDestino = "Dólares";
                    break;
                case 4:
                    resultado = stub.dolaresEuros(cantidad);
                    monedaOrigen = "Dólares"; monedaDestino = "Euros";
                    break;
                default:
                    System.out.println("Opción no válida.");
                    return; // Salimos si la opción es mala
            }

            // Mostramos el resultado limpio
            System.out.println("\n>>> RESULTADO: " + cantidad + " " + monedaOrigen +
                    " son " + resultado + " " + monedaDestino);

        } catch (Exception e) {
            System.err.println("Error en el cliente: " + e.getMessage());
            e.printStackTrace();
        }
    }
}