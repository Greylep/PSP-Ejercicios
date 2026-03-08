package org.example;

// El receptor
public class Bernardo {
    private CifradoSimetrico cifrador;

    public Bernardo(CifradoSimetrico cifrador) {
        this.cifrador = cifrador;
    }

    public void recibirMensaje(String mensajeCifrado) {
        String mensajeDescifrado = cifrador.descifrar(mensajeCifrado);
        System.out.println("Bernardo recibe y descifra: " + mensajeDescifrado);
    }
}