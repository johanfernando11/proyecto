package com.universidad.servicios;

import com.universidad.modelos.Estudiante;
import com.universidad.modelos.Operacion;
import com.universidad.excepciones.EstudianteNoEncontradoException;
import com.universidad.excepciones.PilaDeshacerVaciaException;

import java.util.HashMap;
import java.util.Stack;

/**
 * Gestiona todos los estudiantes del sistema.
 *
 * Estructuras:
 *   HashMap<String, Estudiante> -> busqueda por ID en O(1)
 *   Stack<Operacion> pilaDeshacer -> LIFO, ultima accion se deshace primero
 *   Stack<Operacion> pilaRehacer  -> guarda lo deshecho para poder rehacerlo
 */
public class GestorEstudiantes {

    private HashMap<String, Estudiante> estudiantes;
    private Stack<Operacion>            pilaDeshacer;
    private Stack<Operacion>            pilaRehacer;

    public GestorEstudiantes() {
        this.estudiantes  = new HashMap<>();
        this.pilaDeshacer = new Stack<>();
        this.pilaRehacer  = new Stack<>();
    }

    // =========================================================
    // REGISTRAR
    // =========================================================
    public void registrarEstudiante(String nombre, String id, String email, int semestre) {

        if (id == null || id.trim().isEmpty())
            throw new IllegalArgumentException("El ID no puede estar vacio.");
        if (nombre == null || nombre.trim().isEmpty())
            throw new IllegalArgumentException("El nombre no puede estar vacio.");
        if (semestre < 1 || semestre > 10)
            throw new IllegalArgumentException("Semestre invalido: " + semestre + " (debe ser 1-10).");
        if (estudiantes.containsKey(id.trim()))
            throw new IllegalArgumentException("Ya existe un estudiante con ID: " + id);

        Estudiante nuevo = new Estudiante(nombre.trim(), id.trim(), email.trim(), semestre);
        estudiantes.put(id.trim(), nuevo);

        // Apilar en deshacer: tipo REGISTRAR, estado anterior = null (no existia antes)
        pilaDeshacer.push(new Operacion(
            Operacion.REGISTRAR_ESTUDIANTE,
            "Registrar: " + nombre + " (ID: " + id + ")",
            null, id.trim()
        ));
        pilaRehacer.clear(); // accion nueva invalida los rehacer anteriores

        System.out.println("  Estudiante registrado: " + nombre + " (ID: " + id + ")");
    }

    // =========================================================
    // BUSCAR
    // =========================================================
    public Estudiante buscarEstudiante(String id) throws EstudianteNoEncontradoException {
        if (id == null || id.trim().isEmpty())
            throw new EstudianteNoEncontradoException("El ID no puede estar vacio.");

        Estudiante e = estudiantes.get(id.trim()); // O(1)
        if (e == null)
            throw new EstudianteNoEncontradoException(
                "EstudianteNoEncontradoException - No existe estudiante con ID: " + id);
        return e;
    }

    // =========================================================
    // ELIMINAR
    // =========================================================
    public void eliminarEstudiante(String id) throws EstudianteNoEncontradoException {
        Estudiante aEliminar = buscarEstudiante(id); // lanza excepcion si no existe

        // Guardar el objeto COMPLETO para recuperarlo al deshacer
        pilaDeshacer.push(new Operacion(
            Operacion.ELIMINAR_ESTUDIANTE,
            "Eliminar: " + aEliminar.getNombre() + " (ID: " + id + ")",
            aEliminar, id.trim()
        ));
        pilaRehacer.clear();

        estudiantes.remove(id.trim()); // O(1)
        System.out.println("  Eliminado: " + aEliminar.getNombre() + " (ID: " + id + ")");
    }

    // =========================================================
    // LISTAR
    // =========================================================
    public void listarEstudiantes() {
        if (estudiantes.isEmpty()) {
            System.out.println("  No hay estudiantes registrados.");
            return;
        }
        System.out.println("\n  == ESTUDIANTES ====================================");
        System.out.printf("  %-10s %-22s %-8s %-8s%n", "ID", "Nombre", "Semestre", "Promedio");
        System.out.println("  " + "-".repeat(52));
        for (Estudiante e : estudiantes.values()) {
            System.out.printf("  %-10s %-22s %-8d %.2f%n",
                e.getId(), e.getNombre(), e.getSemestre(), e.promedioAcumulado());
        }
        System.out.println("  Total: " + estudiantes.size() + " estudiante(s)");
    }

    // =========================================================
    // DESHACER
    // =========================================================
    public void deshacer() throws PilaDeshacerVaciaException {
        if (pilaDeshacer.isEmpty())
            throw new PilaDeshacerVaciaException(
                "PilaDeshacerVaciaException - No hay operaciones para deshacer.");

        Operacion op = pilaDeshacer.pop(); // saca el tope (LIFO)
        System.out.println("  Deshaciendo: " + op.getDescripcion());

        switch (op.getTipo()) {
            case Operacion.REGISTRAR_ESTUDIANTE:
                // Deshacer un registro = eliminar al estudiante
                estudiantes.remove(op.getIdAfectado());
                System.out.println("  OK: " + op.getIdAfectado() + " eliminado (registro deshecho).");
                break;

            case Operacion.ELIMINAR_ESTUDIANTE:
                // Deshacer una eliminacion = reinsertar el objeto guardado
                Estudiante recuperado = (Estudiante) op.getEstadoAnterior();
                estudiantes.put(recuperado.getId(), recuperado);
                System.out.println("  OK: " + recuperado.getNombre() + " recuperado.");
                break;

            default:
                System.out.println("  Tipo de operacion no manejado: " + op.getTipo());
        }

        pilaRehacer.push(op); // mover a rehacer
    }

    // =========================================================
    // REHACER
    // =========================================================
    public void rehacer() throws PilaDeshacerVaciaException {
        if (pilaRehacer.isEmpty())
            throw new PilaDeshacerVaciaException(
                "PilaDeshacerVaciaException - No hay operaciones para rehacer.");

        Operacion op = pilaRehacer.pop();
        System.out.println("  Rehaciendo: " + op.getDescripcion());

        switch (op.getTipo()) {
            case Operacion.REGISTRAR_ESTUDIANTE:
                System.out.println("  Para rehacer este registro ingrese los datos nuevamente.");
                break;

            case Operacion.ELIMINAR_ESTUDIANTE:
                Estudiante aEliminar = (Estudiante) op.getEstadoAnterior();
                estudiantes.remove(aEliminar.getId());
                System.out.println("  OK: " + aEliminar.getNombre() + " eliminado nuevamente.");
                break;

            default:
                System.out.println("  Tipo no manejado: " + op.getTipo());
        }

        pilaDeshacer.push(op);
    }

    // =========================================================
    // ESTADO PILAS
    // =========================================================
    public void mostrarEstadoPilas() {
        System.out.println("  Para deshacer: " + pilaDeshacer.size() + " operacion(es)");
        System.out.println("  Para rehacer : " + pilaRehacer.size() + " operacion(es)");
        if (!pilaDeshacer.isEmpty())
            System.out.println("  Ultima accion: " + pilaDeshacer.peek().getDescripcion());
    }

    // =========================================================
    // GETTERS
    // =========================================================
    public HashMap<String, Estudiante> getEstudiantes() { return estudiantes; }
    public int     getCantidad()                         { return estudiantes.size(); }
    public boolean existe(String id)                     { return estudiantes.containsKey(id); }
}
