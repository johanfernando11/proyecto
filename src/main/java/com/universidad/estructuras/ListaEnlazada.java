package com.universidad.estructuras;

/**
 * Lista enlazada simple implementada MANUALMENTE.
 * Usa nuestra clase Nodo<T> como bloque base.
 *
 * Operaciones:
 *   agregar(dato)    -> al final, O(n)
 *   contiene(dato)   -> busqueda lineal, O(n)
 *   eliminar(dato)   -> busqueda + reenlace, O(n)
 */
public class ListaEnlazada<T> {

    private Nodo<T> cabeza;
    private int     tamanio;

    public ListaEnlazada() {
        this.cabeza  = null;
        this.tamanio = 0;
    }

    /** Agrega al final de la lista */
    public void agregar(T dato) {
        Nodo<T> nuevo = new Nodo<>(dato);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo<T> actual = cabeza;
            while (actual.getSiguiente() != null)
                actual = actual.getSiguiente();
            actual.setSiguiente(nuevo);
        }
        tamanio++;
    }

    /** Busca recorriendo nodo a nodo con equals() */
    public boolean contiene(T dato) {
        Nodo<T> actual = cabeza;
        while (actual != null) {
            if (actual.getDato().equals(dato)) return true;
            actual = actual.getSiguiente();
        }
        return false;
    }

    /** Elimina la primera ocurrencia del dato */
    public boolean eliminar(T dato) {
        if (cabeza == null) return false;
        if (cabeza.getDato().equals(dato)) {
            cabeza = cabeza.getSiguiente();
            tamanio--;
            return true;
        }
        Nodo<T> actual = cabeza;
        while (actual.getSiguiente() != null) {
            if (actual.getSiguiente().getDato().equals(dato)) {
                actual.setSiguiente(actual.getSiguiente().getSiguiente());
                tamanio--;
                return true;
            }
            actual = actual.getSiguiente();
        }
        return false;
    }

    public boolean estaVacia()   { return cabeza == null; }
    public int     getTamanio()  { return tamanio; }
    public Nodo<T> getCabeza()   { return cabeza; }

    @Override
    public String toString() {
        if (estaVacia()) return "[Lista vacia]";
        StringBuilder sb = new StringBuilder();
        Nodo<T> actual = cabeza;
        while (actual != null) {
            sb.append(actual.getDato());
            if (actual.getSiguiente() != null) sb.append(" -> ");
            actual = actual.getSiguiente();
        }
        return sb.toString();
    }
}
