package com.uninorte.navigationdemo;

import java.io.Serializable;

/**
 * MODELO DE DATOS: Tarea
 * Representa una tarea en la lista de tareas
 */
public class Tarea implements Serializable {
    private int id;
    private String nombre;
    private String descripcion;
    private String prioridad; // "Alta", "Media", "Baja"
    private boolean completada;

    public Tarea(int id, String nombre, String descripcion, String prioridad) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.prioridad = prioridad;
        this.completada = false;
    }

    // Getters
    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public String getPrioridad() { return prioridad; }
    public boolean isCompletada() { return completada; }

    // Setters
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public void setPrioridad(String prioridad) { this.prioridad = prioridad; }
    public void setCompletada(boolean completada) { this.completada = completada; }

    public String getPrioridadEmoji() {
        switch (prioridad) {
            case "Alta": return "🔴";
            case "Media": return "🟡";
            case "Baja": return "🟢";
            default: return "⚪";
        }
    }
}
