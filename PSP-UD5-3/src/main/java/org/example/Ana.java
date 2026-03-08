package org.example;

// El emisor
public class Ana {
    private CifradoSimetrico cifrador;

    // Inyección de dependencia: Ana necesita un cifrador para funcionar
    public Ana(CifradoSimetrico cifrador) {
        this.cifrador = cifrador;
    }

    public String enviarMensaje(String mensaje) {
        System.out.println("Ana escribe mensaje: " + mensaje);
        String mensajeCifrado = cifrador.cifrar(mensaje);
        System.out.println("Ana cifra el mensaje y obtiene: " + mensajeCifrado);
        return mensajeCifrado;
    }
}