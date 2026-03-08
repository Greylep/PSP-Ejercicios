package org.example;

// Archivo: Main.java
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Entrada de datos
        System.out.println(" - CONFIGURACIÓN - ");
        System.out.print("Mensaje secreto: ");
        String mensaje = sc.nextLine();

        System.out.print("Cifrado numérico : ");
        int clave = sc.nextInt();

        // 2. Inicialización de herramientas (Modelos)
        CifradoSimetrico cifradorAna = new CifradoSimetrico(clave);
        CifradoSimetrico cifradorBernardo = new CifradoSimetrico(clave);

        // 3. Inicialización de actores
        Ana ana = new Ana(cifradorAna);
        Bernardo bernardo = new Bernardo(cifradorBernardo);
        Atacante atacante = new Atacante();

        // 4. Inicialización del medio
        CanalInseguro canal = new CanalInseguro(atacante);

        // 5. Ejecución de la simulación
        System.out.println("  - INICIO DE TRANSMISIÓN - ");

        // Paso A: Ana cifra
        String paquete = ana.enviarMensaje(mensaje);

        // Paso B: El paquete viaja por la red (y es interceptado)
        String paqueteRecibido = canal.enviar(paquete);

        // Paso C: Bernardo recibe y descifra
        bernardo.recibirMensaje(paqueteRecibido);

        System.out.println(" - FIN DE TRANSMISIÓN - ");
        sc.close();
    }
}

