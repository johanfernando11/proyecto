package com.universidad.excepciones;
/** Se lanza cuando se busca un ID que no existe en el sistema. */
public class EstudianteNoEncontradoException extends Exception {
    public EstudianteNoEncontradoException(String mensaje) { super(mensaje); }
}
