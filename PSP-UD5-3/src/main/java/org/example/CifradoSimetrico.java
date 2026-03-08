package org.example;

// Lógica del cifrado
class CifradoSimetrico {
    private int clave;

    public CifradoSimetrico(int clave) {
        this.clave = clave;
    }

    // Método para cifrar: Suma la clave a cada letra
    public String cifrar(String mensaje) {
        String resultado = "";
        for (int i = 0; i < mensaje.length(); i++) {
            // Obtenemos el caracter, le sumamos la clave y lo convertimos de nuevo a caracter
            char caracterCifrado = (char) (mensaje.charAt(i) + clave);
            resultado += caracterCifrado;
        }
        return resultado;
    }

    // Método para descifrar: Resta la clave
    public String descifrar(String mensajeCifrado) {
        String resultado = "";
        for (int i = 0; i < mensajeCifrado.length(); i++) {
            char caracterDescifrado = (char) (mensajeCifrado.charAt(i) - clave);
            resultado += caracterDescifrado;
        }
        return resultado;
    }
}
