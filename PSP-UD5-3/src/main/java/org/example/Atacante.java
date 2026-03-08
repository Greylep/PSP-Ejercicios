package org.example;

// Interceptor
public class Atacante {
    public void interceptar(String mensaje) {
        System.out.println("--- [ALERTA] Atacante intercepta: " + mensaje + " ---");
        System.out.println("--- [FAIL] El atacante no tiene la clave y no entiende nada (aunque va a hacerle ingenieria inversa jeje) ---");
    }
}