package com.universidad.excepciones;
/** Se lanza cuando se opera sobre una cola de espera vacia. */
public class ColaDeEsperaVaciaException extends Exception {
    public ColaDeEsperaVaciaException(String mensaje) { super(mensaje); }
}
