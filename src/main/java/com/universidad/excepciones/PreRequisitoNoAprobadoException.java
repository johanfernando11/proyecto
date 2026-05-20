package com.universidad.excepciones;
/** Se lanza cuando el estudiante no ha aprobado los prerequisitos requeridos. */
public class PreRequisitoNoAprobadoException extends Exception {
    public PreRequisitoNoAprobadoException(String mensaje) { super(mensaje); }
}
