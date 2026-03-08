package org.example;

public class FirmaDigital {

    /**
     * FIRMAR: Genera un hash combinando el MENSAJE + CLAVE PRIVADA.
     * Esto asegura que solo el dueño de la clave privada pudo crear esta firma.
     */
    public String firmar(String mensaje, String clavePrivada) {
        // Truco de simulación: Extraemos el secreto real (quitando "PRIV-")
        String secreto = clavePrivada.replace("PRIV-", "");

        // La firma es el HASH de (Mensaje + Secreto)
        return HashUtil.hash(mensaje + secreto);
    }

    /**
     * VERIFICAR: Comprueba si la firma coincide con el mensaje y la clave pública.
     */
    public boolean verificar(String mensajeOriginal, String firmaRecibida, String clavePublica) {
        // Truco de simulación: Extraemos el mismo secreto (quitando "PUB-")
        String secreto = clavePublica.replace("PUB-", "");

        // Recalculamos la firma nosotros mismos
        String firmaCalculada = HashUtil.hash(mensajeOriginal + secreto);

        // Comparamos: Si lo que calculo yo es igual a lo que me enviaron, es auténtico.
        return firmaCalculada.equals(firmaRecibida);
    }
}