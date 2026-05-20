package com.universidad.modelos;

/**
 * Guarda el estado de una accion para poder deshacerla/rehacerla.
 * Se apila en Stack<Operacion> dentro de GestorEstudiantes.
 */
public class Operacion {

    public static final String REGISTRAR_ESTUDIANTE = "REGISTRAR_ESTUDIANTE";
    public static final String ELIMINAR_ESTUDIANTE  = "ELIMINAR_ESTUDIANTE";
    public static final String INSCRIBIR_MATERIA    = "INSCRIBIR_MATERIA";
    public static final String CANCELAR_INSCRIPCION = "CANCELAR_INSCRIPCION";
    public static final String REGISTRAR_NOTA       = "REGISTRAR_NOTA";
    public static final String RESERVAR_HORARIO     = "RESERVAR_HORARIO";

    private String tipo;
    private String descripcion;
    private Object estadoAnterior; // Object para poder guardar cualquier tipo
    private String idAfectado;

    public Operacion(String tipo, String descripcion, Object estadoAnterior, String idAfectado) {
        this.tipo           = tipo;
        this.descripcion    = descripcion;
        this.estadoAnterior = estadoAnterior;
        this.idAfectado     = idAfectado;
    }

    public String getTipo()           { return tipo; }
    public String getDescripcion()    { return descripcion; }
    public Object getEstadoAnterior() { return estadoAnterior; }
    public String getIdAfectado()     { return idAfectado; }

    @Override
    public String toString() { return "[" + tipo + "] " + descripcion; }
}
