package com.universidad.modelos;

/**
 * Aula con MATRIZ NATIVA boolean[7][24].
 *   Filas 0-6  = dias (0=Dom, 1=Lun...6=Sab)
 *   Cols  0-23 = horas del dia
 *   true=OCUPADO, false=LIBRE
 */
public class Aula {

    private static final String[] DIAS = {
        "Domingo","Lunes","Martes","Miercoles","Jueves","Viernes","Sabado"
    };

    private String      nombre;
    private int         capacidad;
    private boolean[][] horario; // LA MATRIZ OBLIGATORIA

    public Aula(String nombre, int capacidad) {
        this.nombre    = nombre;
        this.capacidad = capacidad;
        this.horario   = new boolean[7][24]; // false por defecto = todo libre
    }

    /** Reserva bloque. Verifica disponibilidad antes de marcar. */
    public boolean reservar(int dia, int horaInicio, int duracion) {
        if (!rangoValido(dia, horaInicio, duracion)) return false;
        // Paso 1: verificar que todas las horas estén libres
        for (int h = horaInicio; h < horaInicio + duracion; h++) {
            if (horario[dia][h]) {
                System.out.println("  Error: " + DIAS[dia] + " " + h + ":00 ya esta ocupado.");
                return false;
            }
        }
        // Paso 2: marcar como ocupado
        for (int h = horaInicio; h < horaInicio + duracion; h++)
            horario[dia][h] = true;
        System.out.println("  Reserva OK: " + nombre + " | " + DIAS[dia]
            + " " + horaInicio + ":00 por " + duracion + " hora(s)");
        return true;
    }

    /** Libera un bloque de horas. */
    public boolean liberar(int dia, int horaInicio, int duracion) {
        if (!rangoValido(dia, horaInicio, duracion)) return false;
        for (int h = horaInicio; h < horaInicio + duracion; h++)
            horario[dia][h] = false;
        System.out.println("  Liberado: " + nombre + " | " + DIAS[dia]
            + " " + horaInicio + ":00 (" + duracion + " hora(s))");
        return true;
    }

    /** @return true si LIBRE, false si OCUPADO */
    public boolean consultarDisponibilidad(int dia, int hora) {
        if (dia < 0 || dia >= 7 || hora < 0 || hora >= 24) return false;
        return !horario[dia][hora];
    }

    public void mostrarHorario() {
        System.out.println("\n  Horario: " + nombre + " (cap: " + capacidad + ")");
        System.out.printf("  %-7s", "Hora");
        for (String d : DIAS) System.out.printf("%-10s", d.substring(0,3));
        System.out.println();
        System.out.println("  " + "-".repeat(77));
        for (int h = 7; h <= 20; h++) {
            System.out.printf("  %02d:00  ", h);
            for (int d = 0; d < 7; d++)
                System.out.printf("%-10s", horario[d][h] ? "[OCUPADO] " : "[LIBRE]   ");
            System.out.println();
        }
    }

    public boolean[][] copiarHorario() {
        boolean[][] c = new boolean[7][24];
        for (int i = 0; i < 7; i++) System.arraycopy(horario[i], 0, c[i], 0, 24);
        return c;
    }

    public void restaurarHorario(boolean[][] ant) {
        for (int i = 0; i < 7; i++) System.arraycopy(ant[i], 0, horario[i], 0, 24);
    }

    private boolean rangoValido(int dia, int hora, int dur) {
        if (dia < 0 || dia >= 7)           { System.out.println("  Dia invalido: " + dia); return false; }
        if (hora < 0 || hora >= 24)         { System.out.println("  Hora invalida: " + hora); return false; }
        if (dur <= 0 || hora + dur > 24)    { System.out.println("  Duracion invalida: " + dur); return false; }
        return true;
    }

    public String      getNombre()         { return nombre; }
    public int         getCapacidad()      { return capacidad; }
    public boolean[][] getHorario()        { return horario; }

    @Override
    public String toString() { return "Aula: " + nombre + " | Capacidad: " + capacidad; }
}
