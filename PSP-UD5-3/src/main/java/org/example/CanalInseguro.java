package org.example;

// Simulacion de infraestructura comprometida
public class CanalInseguro {
    private Atacante atacante;

    public CanalInseguro(Atacante atacante) {
        this.atacante = atacante;
    }

    // El mensaje pasa por aquí, el atacante lo ve y luego sigue su camino.
    public String enviar(String mensajeCifrado) {
        atacante.interceptar(mensajeCifrado);
        return mensajeCifrado;
    }
}
