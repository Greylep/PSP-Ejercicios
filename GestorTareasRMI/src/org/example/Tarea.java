package org.example;

import java.io.Serializable;

// Implementamos serializable para viajar por la red
public class Tarea implements Serializable {
    private int id;
    private String descripcion;
    private boolean completada;

    public Tarea(int id, String descripcion) {
        this.id = id;
        this.descripcion = descripcion;
        this.completada = false; // Por defecto está pendiente
    }

    // Setters y getters
    public int getId() { return id; }

    public String getDescripcion() { return descripcion; }

    public boolean isCompletada() { return completada; }
    public void setCompletada(boolean completada) { this.completada = completada; }

    // Metodo to string para visualizar
    @Override
    public String toString() {
        String estado = completada ? "[COMPLETADA]" : "[PENDIENTE]";
        return "[#" + id + "] " + estado + " " + descripcion;
    }
}