package com.universidad.modelos;

import java.util.LinkedList;

/**
 * Hereda de Persona. Agrega notas y historial.
 *
 * Estructuras:
 *   double[10][20]   -> matriz nativa obligatoria para notas
 *   LinkedList<String> -> historial de materias aprobadas
 */
public class Estudiante extends Persona {

    private int semestre;

    // MATRIZ NATIVA: notas[semestre][materia], -1.0 = sin nota
    private double[][] notas;
    private int[]      contadorPorSemestre; // cuantas materias hay por semestre

    // LinkedList de Java (implementa lista doblemente enlazada internamente)
    private LinkedList<String> historialAprobadas;

    public Estudiante(String nombre, String id, String email, int semestre) {
        super(nombre, id, email);
        this.semestre = semestre;

        this.notas = new double[10][20];
        for (int i = 0; i < 10; i++)
            for (int j = 0; j < 20; j++)
                this.notas[i][j] = -1.0;

        this.contadorPorSemestre = new int[10];
        this.historialAprobadas  = new LinkedList<>();
    }

    /** Guarda nota en la matriz. Si >= 3.0 agrega al historial. */
    public boolean registrarNota(int semestre, String codigoMateria, double nota) {
        int idx = semestre - 1;
        if (idx < 0 || idx >= 10) {
            System.out.println("  Semestre invalido: " + semestre);
            return false;
        }
        if (contadorPorSemestre[idx] >= 20) {
            System.out.println("  Semestre " + semestre + " lleno (max 20 materias).");
            return false;
        }
        notas[idx][contadorPorSemestre[idx]] = nota;
        contadorPorSemestre[idx]++;
        if (nota >= 3.0) historialAprobadas.add(codigoMateria);
        return true;
    }

    /** Promedio de un semestre especifico (1-based) */
    public double promedioPorSemestre(int semestre) {
        int idx = semestre - 1;
        if (idx < 0 || idx >= 10) return 0.0;
        double suma = 0; int cnt = 0;
        for (int j = 0; j < 20; j++)
            if (notas[idx][j] != -1.0) { suma += notas[idx][j]; cnt++; }
        return cnt > 0 ? suma / cnt : 0.0;
    }

    /** Promedio de todos los semestres con notas */
    public double promedioAcumulado() {
        double suma = 0; int cnt = 0;
        for (int i = 0; i < 10; i++)
            for (int j = 0; j < 20; j++)
                if (notas[i][j] != -1.0) { suma += notas[i][j]; cnt++; }
        return cnt > 0 ? suma / cnt : 0.0;
    }

    /** Verifica si el estudiante aprobo una materia */
    public boolean haAprobado(String codigo) {
        return historialAprobadas.contains(codigo);
    }

    // POLIMORFISMO: sobrescritura de mostrarInfo()
    @Override
    public void mostrarInfo() {
        System.out.println("+------------------------------------------+");
        System.out.println("|          DATOS DEL ESTUDIANTE            |");
        System.out.println("+------------------------------------------+");
        System.out.println("  ID        : " + getId());
        System.out.println("  Nombre    : " + getNombre());
        System.out.println("  Email     : " + getEmail());
        System.out.println("  Semestre  : " + semestre);
        System.out.printf ("  Promedio  : %.2f%n", promedioAcumulado());
        System.out.println("  Aprobadas : " + historialAprobadas);
        System.out.println("+------------------------------------------+");
    }

    // Getters y Setters
    public int       getSemestre()                     { return semestre; }
    public void      setSemestre(int s)                { this.semestre = s; }
    public double[][] getNotas()                       { return notas; }
    public void       setNotas(double[][] n)           { this.notas = n; }
    public int[]      getContadorPorSemestre()         { return contadorPorSemestre; }
    public LinkedList<String> getHistorialAprobadas()  { return historialAprobadas; }

    @Override
    public String toString() {
        return super.toString() + " | Semestre: " + semestre
             + String.format(" | Promedio: %.2f", promedioAcumulado());
    }
}
