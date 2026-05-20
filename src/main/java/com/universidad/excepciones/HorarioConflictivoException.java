package com.universidad.excepciones;
/** Se lanza cuando se intenta reservar una hora ya ocupada. */
public class HorarioConflictivoException extends Exception {
    public HorarioConflictivoException(String mensaje) { super(mensaje); }
}
