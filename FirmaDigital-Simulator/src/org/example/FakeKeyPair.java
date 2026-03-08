package org.example;

import java.util.UUID;

public class FakeKeyPair {
    private String privateKey;
    private String publicKey;

    public FakeKeyPair() {
        // Generamos un identificador único aleatorio
        String secretoComun = UUID.randomUUID().toString();

        // Creamos las claves simuladas
        // Ambas contienen el mismo secreto, pero con distinta etiqueta
        this.privateKey = "PRIV-" + secretoComun;
        this.publicKey = "PUB-" + secretoComun;
    }

    public String getPrivateKey() { return privateKey; }
    public String getPublicKey() { return publicKey; }
}