package com.universidad.modelos;

import java.util.LinkedList;
import java.util.Queue;
import java.util.ArrayDeque;

/**
 * Representa una materia universitaria.
 * Estructuras:
 *   LinkedList<String> prerequisitos   -> lista de codigos de materias requeridas
 *   LinkedList<String> inscritos       -> estudiantes actualmente inscritos
 *   Queue<String>      colaEspera      -> cola FIFO cuando no hay cupos
 */
public class Materia {

    private String codigo;
    private String nombre;
    private int    cuposMax;
    private int    cuposOcupados;
    private int    creditos;

    private LinkedList<String> prerequisitos;
    private LinkedList<String> inscritos;
    private Queue<String>      colaEspera;

    public Materia(String codigo, String nombre, int cuposMax, int creditos) {
        this.codigo        = codigo;
        this.nombre        = nombre;
        this.cuposMax      = cuposMax;
        this.cuposOcupados = 0;
        this.creditos      = creditos;
        this.prerequisitos = new LinkedList<>();
        this.inscritos     = new LinkedList<>();
        this.colaEspera    = new ArrayDeque<>();
    }

    public void   agregarPrerequisito(String cod)  { prerequisitos.add(cod); }
    public boolean esPrerequisito(String cod)       { return prerequisitos.contains(cod); }
    public boolean tienePrerequisitos()             { return !prerequisitos.isEmpty(); }
    public boolean estaInscrito(String id)          { return inscritos.contains(id); }
    public boolean hayDisponibilidad()              { return cuposOcupados < cuposMax; }
    public int     getCuposDisponibles()            { return cuposMax - cuposOcupados; }

    /** @return true = inscrito con cupo, false = fue a cola de espera */
    public boolean inscribir(String idEstudiante) {
        if (cuposOcupados < cuposMax) {
            inscritos.add(idEstudiante);
            cuposOcupados++;
            return true;
        }
        colaEspera.offer(idEstudiante);
        return false;
    }

    /** Cancela inscripcion. Asigna cupo al primero en cola si existe. */
    public String cancelar(String idEstudiante) {
        if (!inscritos.remove(idEstudiante)) return null;
        cuposOcupados--;
        if (!colaEspera.isEmpty()) {
            String siguiente = colaEspera.poll();
            inscritos.add(siguiente);
            cuposOcupados++;
            return siguiente;
        }
        return null;
    }

    public void mostrarInfo() {
        System.out.println("  Codigo   : " + codigo);
        System.out.println("  Nombre   : " + nombre);
        System.out.println("  Creditos : " + creditos);
        System.out.println("  Cupos    : " + cuposOcupados + "/" + cuposMax);
        System.out.println("  Prereqs  : " + (prerequisitos.isEmpty() ? "Ninguno" : prerequisitos));
        System.out.println("  En espera: " + colaEspera.size());
    }

    public void mostrarColaEspera() {
        if (colaEspera.isEmpty()) { System.out.println("  Cola vacia."); return; }
        int pos = 1;
        for (String id : colaEspera)
            System.out.println("    Posicion " + pos++ + ": " + id);
        System.out.println("  Total en espera: " + colaEspera.size());
    }

    // Getters
    public String             getCodigo()       { return codigo; }
    public String             getNombre()       { return nombre; }
    public int                getCuposMax()     { return cuposMax; }
    public int                getCuposOcupados(){ return cuposOcupados; }
    public int                getCreditos()     { return creditos; }
    public LinkedList<String> getPrerequisitos(){ return prerequisitos; }
    public LinkedList<String> getInscritos()    { return inscritos; }
    public Queue<String>      getColaEspera()   { return colaEspera; }

    @Override
    public String toString() {
        return codigo + " - " + nombre + " [" + cuposOcupados + "/" + cuposMax + " cupos]";
    }
}
