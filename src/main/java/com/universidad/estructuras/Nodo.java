package com.universidad.estructuras;

/**
 * Nodo generico para lista enlazada manual.
 * Cada nodo guarda un dato y apunta al siguiente nodo.
 */
public class Nodo<T> {

    private T       dato;
    private Nodo<T> siguiente;

    public Nodo(T dato) {
        this.dato      = dato;
        this.siguiente = null;
    }

    public T       getDato()                    { return dato; }
    public void    setDato(T dato)              { this.dato = dato; }
    public Nodo<T> getSiguiente()               { return siguiente; }
    public void    setSiguiente(Nodo<T> sig)    { this.siguiente = sig; }

    @Override
    public String toString() { return "Nodo(" + dato + ")"; }
}
