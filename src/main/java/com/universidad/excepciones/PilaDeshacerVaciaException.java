package com.universidad.excepciones;
/** Se lanza cuando se intenta deshacer/rehacer y la pila esta vacia. */
public class PilaDeshacerVaciaException extends Exception {
    public PilaDeshacerVaciaException(String mensaje) { super(mensaje); }
}
