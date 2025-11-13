package com.uninorte.navigationdemo;

import java.util.ArrayList;
import java.util.List;

/**
 * GESTOR DE TAREAS
 * Maneja la lista de tareas de forma estática (simple para la demo)
 * En una app real, esto sería una base de datos o ViewModel
 */
public class TareasManager {
    private static List<Tarea> tareas = new ArrayList<>();
    private static int nextId = 1;

    static {
        // Datos de ejemplo iniciales
        tareas.add(new Tarea(nextId++, "Estudiar Navigation Component", 
            "Preparar presentación para la clase", "Alta"));
        tareas.add(new Tarea(nextId++, "Compilar el APK", 
            "Generar APK funcional de la app", "Alta"));
        tareas.add(new Tarea(nextId++, "Hacer ejercicios de Java", 
            "Completar ejercicios del capítulo 5", "Media"));
    }

    public static List<Tarea> getTareas() {
        return tareas;
    }

    public static void agregarTarea(String nombre, String descripcion, String prioridad) {
        tareas.add(new Tarea(nextId++, nombre, descripcion, prioridad));
    }

    public static Tarea getTareaPorId(int id) {
        for (Tarea tarea : tareas) {
            if (tarea.getId() == id) {
                return tarea;
            }
        }
        return null;
    }

    public static void eliminarTarea(int id) {
        tareas.removeIf(tarea -> tarea.getId() == id);
    }

    public static void marcarCompletada(int id) {
        Tarea tarea = getTareaPorId(id);
        if (tarea != null) {
            tarea.setCompletada(!tarea.isCompletada());
        }
    }
}
