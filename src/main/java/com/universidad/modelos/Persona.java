package com.universidad.modelos;

/**
 * CLASE ABSTRACTA BASE - Nunca se instancia directamente.
 * Demuestra: Herencia + Encapsulamiento + Polimorfismo.
 */
public abstract class Persona {

    private String nombre;
    private String id;
    private String email;

    public Persona(String nombre, String id, String email) {
        this.nombre = nombre;
        this.id     = id;
        this.email  = email;
    }

    // Método abstracto: cada hijo DEBE implementarlo (polimorfismo)
    public abstract void mostrarInfo();

    // Getters y Setters
    public String getNombre()            { return nombre; }
    public void   setNombre(String n)    { this.nombre = n; }
    public String getId()                { return id; }
    public void   setId(String id)       { this.id = id; }
    public String getEmail()             { return email; }
    public void   setEmail(String email) { this.email = email; }

    @Override
    public String toString() {
        return "ID: " + id + " | Nombre: " + nombre + " | Email: " + email;
    }
}
