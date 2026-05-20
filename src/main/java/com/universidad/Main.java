package com.universidad;

import com.universidad.modelos.Estudiante;
import com.universidad.modelos.Materia;
import com.universidad.modelos.Aula;
import com.universidad.servicios.GestorEstudiantes;
import com.universidad.excepciones.EstudianteNoEncontradoException;
import com.universidad.excepciones.PilaDeshacerVaciaException;

import java.util.Scanner;
import java.util.TreeMap;

/**
 * Clase principal. Punto de entrada del programa.
 *
 * Para compilar y ejecutar (desde la carpeta SistemaAcademico/):
 *   bash compilar.sh
 *
 * O manualmente:
 *   mkdir -p bin
 *   find src -name "*.java" | xargs javac -d bin -encoding UTF-8
 *   java -cp bin com.universidad.Main
 */
public class Main {

    private static Scanner          scanner           = new Scanner(System.in);
    private static GestorEstudiantes gestorEstudiantes = new GestorEstudiantes();
    private static TreeMap<String, Materia> materias  = new TreeMap<>();
    private static TreeMap<String, Aula>    aulas     = new TreeMap<>();

    public static void main(String[] args) {
        System.out.println("============================================================");
        System.out.println("  PLANIFICACION ACADEMICA - SISTEMA UNIVERSITARIO");
        System.out.println("  Estructuras de Datos | Java 17");
        System.out.println("============================================================");

        cargarDatosEjemplo();

        boolean continuar = true;
        while (continuar) {
            mostrarMenu();
            int opcion = leerEntero("Seleccione una opcion: ");
            continuar = ejecutar(opcion);
        }

        System.out.println("\n  Hasta luego.");
        scanner.close();
    }

    // =========================================================
    // MENU
    // =========================================================
    private static void mostrarMenu() {
        System.out.println("\n============================================================");
        System.out.println("  === GESTION DE ESTUDIANTES ===");
        System.out.println("   1. Registrar estudiante");
        System.out.println("   2. Buscar estudiante por ID");
        System.out.println("   3. Listar todos los estudiantes");
        System.out.println("   4. Eliminar estudiante");
        System.out.println("   5. Ver reporte de notas");
        System.out.println("  === GESTION DE MATERIAS ===");
        System.out.println("   6. Crear materia");
        System.out.println("   7. Listar materias (TreeMap ordenado)");
        System.out.println("   8. Inscribir estudiante en materia");
        System.out.println("   9. Cancelar inscripcion");
        System.out.println("  10. Ver cola de espera");
        System.out.println("  === GESTION DE HORARIOS ===");
        System.out.println("  11. Reservar horario en aula");
        System.out.println("  12. Consultar disponibilidad");
        System.out.println("  13. Ver horario completo del aula");
        System.out.println("  === DESHACER / REHACER ===");
        System.out.println("  14. Deshacer ultima operacion");
        System.out.println("  15. Rehacer operacion");
        System.out.println("  16. Ver estado de las pilas");
        System.out.println("  === SALIR ===");
        System.out.println("  17. Salir");
        System.out.println("============================================================");
    }

    private static boolean ejecutar(int op) {
        System.out.println();
        switch (op) {
            case  1: menuRegistrar();          break;
            case  2: menuBuscar();             break;
            case  3: gestorEstudiantes.listarEstudiantes(); break;
            case  4: menuEliminar();           break;
            case  5: menuReporte();            break;
            case  6: menuCrearMateria();       break;
            case  7: listarMaterias();         break;
            case  8: menuInscribir();          break;
            case  9: menuCancelar();           break;
            case 10: menuColaEspera();         break;
            case 11: menuReservarHorario();    break;
            case 12: menuConsultarDisponibilidad(); break;
            case 13: menuVerHorario();         break;
            case 14: menuDeshacer();           break;
            case 15: menuRehacer();            break;
            case 16: gestorEstudiantes.mostrarEstadoPilas(); break;
            case 17: return false;
            default: System.out.println("  Opcion invalida (1-17).");
        }
        return true;
    }

    // =========================================================
    // OPCIONES ESTUDIANTES
    // =========================================================
    private static void menuRegistrar() {
        System.out.println("--- REGISTRAR ESTUDIANTE ---");
        String id       = leerTexto("ID           : ");
        String nombre   = leerTexto("Nombre       : ");
        String email    = leerTexto("Email        : ");
        int    semestre = leerEntero("Semestre(1-10): ");
        try {
            gestorEstudiantes.registrarEstudiante(nombre, id, email, semestre);
        } catch (IllegalArgumentException e) {
            System.out.println("  Error: " + e.getMessage());
        }
    }

    private static void menuBuscar() {
        System.out.println("--- BUSCAR ESTUDIANTE ---");
        String id = leerTexto("ID: ");
        try {
            gestorEstudiantes.buscarEstudiante(id).mostrarInfo();
        } catch (EstudianteNoEncontradoException e) {
            System.out.println("  Error: " + e.getMessage());
        }
    }

    private static void menuEliminar() {
        System.out.println("--- ELIMINAR ESTUDIANTE ---");
        String id = leerTexto("ID: ");
        try {
            gestorEstudiantes.eliminarEstudiante(id);
        } catch (EstudianteNoEncontradoException e) {
            System.out.println("  Error: " + e.getMessage());
        }
    }

    private static void menuReporte() {
        System.out.println("--- REPORTE DE NOTAS ---");
        String id = leerTexto("ID: ");
        try {
            Estudiante e = gestorEstudiantes.buscarEstudiante(id);
            System.out.println("\n  Reporte de: " + e.getNombre());
            System.out.println("  " + "-".repeat(40));
            double[][] notas = e.getNotas();
            for (int i = 0; i < 10; i++) {
                boolean hay = false;
                StringBuilder sb = new StringBuilder("  Semestre " + (i+1) + ": ");
                for (int j = 0; j < 20; j++) {
                    if (notas[i][j] != -1.0) { sb.append(String.format("%.1f  ", notas[i][j])); hay = true; }
                }
                if (hay) {
                    System.out.println(sb);
                    System.out.printf("    Promedio: %.2f%n", e.promedioPorSemestre(i+1));
                }
            }
            System.out.println("  " + "-".repeat(40));
            System.out.printf("  Promedio acumulado: %.2f%n", e.promedioAcumulado());
        } catch (EstudianteNoEncontradoException e) {
            System.out.println("  Error: " + e.getMessage());
        }
    }

    // =========================================================
    // OPCIONES MATERIAS
    // =========================================================
    private static void menuCrearMateria() {
        System.out.println("--- CREAR MATERIA ---");
        String codigo   = leerTexto("Codigo (ej: CALC101): ");
        String nombre   = leerTexto("Nombre              : ");
        int    cupos    = leerEntero("Cupos maximos       : ");
        int    creditos = leerEntero("Creditos            : ");
        if (materias.containsKey(codigo)) {
            System.out.println("  Error: ya existe la materia " + codigo); return;
        }
        Materia m = new Materia(codigo, nombre, cupos, creditos);
        String resp = leerTexto("Tiene prerequisito? (s/n): ");
        if (resp.equalsIgnoreCase("s")) {
            String pre = leerTexto("Codigo del prerequisito: ");
            m.agregarPrerequisito(pre);
            System.out.println("  Prerequisito agregado: " + pre);
        }
        materias.put(codigo, m);
        System.out.println("  Materia creada: " + m);
    }

    private static void listarMaterias() {
        if (materias.isEmpty()) { System.out.println("  No hay materias."); return; }
        System.out.println("\n  == MATERIAS (orden alfabetico) ====================");
        for (Materia m : materias.values()) System.out.println("  " + m);
    }

    private static void menuInscribir() {
        System.out.println("--- INSCRIBIR EN MATERIA ---");
        String idEstu = leerTexto("ID estudiante: ");
        String codMat = leerTexto("Codigo materia: ");
        try {
            Estudiante e = gestorEstudiantes.buscarEstudiante(idEstu);
            Materia    m = materias.get(codMat);
            if (m == null) { System.out.println("  Error: materia no existe."); return; }
            if (m.estaInscrito(idEstu)) { System.out.println("  Ya esta inscrito."); return; }
            // Verificar prerequisitos
            for (String pre : m.getPrerequisitos()) {
                if (!e.haAprobado(pre)) {
                    System.out.println("  Error: no ha aprobado el prerequisito: " + pre);
                    return;
                }
            }
            boolean ok = m.inscribir(idEstu);
            if (ok) System.out.println("  Inscripcion exitosa. Cupos restantes: " + m.getCuposDisponibles());
            else    System.out.println("  Sin cupo. " + e.getNombre() + " en cola de espera (pos " + m.getColaEspera().size() + ").");
        } catch (EstudianteNoEncontradoException ex) {
            System.out.println("  Error: " + ex.getMessage());
        }
    }

    private static void menuCancelar() {
        System.out.println("--- CANCELAR INSCRIPCION ---");
        String idEstu = leerTexto("ID estudiante: ");
        String codMat = leerTexto("Codigo materia: ");
        Materia m = materias.get(codMat);
        if (m == null) { System.out.println("  Error: materia no existe."); return; }
        String siguiente = m.cancelar(idEstu);
        if (siguiente != null) System.out.println("  Cancelado. Cupo asignado a: " + siguiente);
        else                   System.out.println("  Cancelado. Cola de espera vacia.");
    }

    private static void menuColaEspera() {
        System.out.println("--- COLA DE ESPERA ---");
        String cod = leerTexto("Codigo materia: ");
        Materia m  = materias.get(cod);
        if (m == null) { System.out.println("  Error: materia no existe."); return; }
        m.mostrarColaEspera();
    }

    // =========================================================
    // OPCIONES HORARIOS
    // =========================================================
    private static void menuReservarHorario() {
        System.out.println("--- RESERVAR HORARIO ---");
        String nom = leerTexto("Nombre del aula (ej: Aula-101): ");
        if (!aulas.containsKey(nom)) {
            int cap = leerEntero("Aula nueva. Capacidad: ");
            aulas.put(nom, new Aula(nom, cap));
            System.out.println("  Aula creada: " + nom);
        }
        System.out.println("  Dias: 0=Dom 1=Lun 2=Mar 3=Mie 4=Jue 5=Vie 6=Sab");
        int dia = leerEntero("Dia      : ");
        int hora = leerEntero("Hora(0-23): ");
        int dur  = leerEntero("Duracion : ");
        aulas.get(nom).reservar(dia, hora, dur);
    }

    private static void menuConsultarDisponibilidad() {
        System.out.println("--- CONSULTAR DISPONIBILIDAD ---");
        String nom = leerTexto("Nombre del aula: ");
        Aula a = aulas.get(nom);
        if (a == null) { System.out.println("  Aula no existe."); return; }
        System.out.println("  Dias: 0=Dom 1=Lun 2=Mar 3=Mie 4=Jue 5=Vie 6=Sab");
        int dia  = leerEntero("Dia : ");
        int hora = leerEntero("Hora: ");
        System.out.println("  " + nom + " | Dia " + dia + " Hora " + hora
            + ": " + (a.consultarDisponibilidad(dia, hora) ? "LIBRE" : "OCUPADO"));
    }

    private static void menuVerHorario() {
        System.out.println("--- VER HORARIO ---");
        String nom = leerTexto("Nombre del aula: ");
        Aula a = aulas.get(nom);
        if (a == null) { System.out.println("  Aula no existe."); return; }
        a.mostrarHorario();
    }

    // =========================================================
    // OPCIONES PILAS
    // =========================================================
    private static void menuDeshacer() {
        try { gestorEstudiantes.deshacer(); }
        catch (PilaDeshacerVaciaException e) { System.out.println("  Error: " + e.getMessage()); }
    }

    private static void menuRehacer() {
        try { gestorEstudiantes.rehacer(); }
        catch (PilaDeshacerVaciaException e) { System.out.println("  Error: " + e.getMessage()); }
    }

    // =========================================================
    // DATOS DE EJEMPLO (para no tener que escribir todo al probar)
    // =========================================================
    private static void cargarDatosEjemplo() {
        System.out.println("  Cargando datos de ejemplo...");
        try {
            gestorEstudiantes.registrarEstudiante("Ana Maria Gomez",  "2024001", "ana@uni.edu",    3);
            gestorEstudiantes.registrarEstudiante("Juan Perez Lopez",  "2024002", "juan@uni.edu",   1);
            gestorEstudiantes.registrarEstudiante("Maria Lopez Ruiz",  "2024003", "maria@uni.edu",  2);
            gestorEstudiantes.registrarEstudiante("Carlos Ruiz Silva", "2024004", "carlos@uni.edu", 4);

            // Notas de ejemplo para Ana
            Estudiante ana = gestorEstudiantes.buscarEstudiante("2024001");
            ana.registrarNota(1, "CALC101", 4.5);
            ana.registrarNota(1, "FIS101",  3.8);
            ana.registrarNota(2, "CALC102", 3.5);

        } catch (Exception e) {
            System.out.println("  Error cargando datos: " + e.getMessage());
        }

        Materia c1 = new Materia("CALC101", "Calculo I",      3, 4);
        Materia c2 = new Materia("CALC102", "Calculo II",     3, 4);
        Materia p1 = new Materia("PROG101", "Programacion I", 5, 3);
        c2.agregarPrerequisito("CALC101");

        materias.put("CALC101", c1);
        materias.put("CALC102", c2);
        materias.put("PROG101", p1);

        aulas.put("Aula-101", new Aula("Aula-101", 35));
        aulas.put("Lab-Sistemas", new Aula("Lab-Sistemas", 20));

        System.out.println("  Listo. Estudiantes: 4 | Materias: 3 | Aulas: 2");
    }

    // =========================================================
    // UTILIDADES
    // =========================================================
    private static String leerTexto(String msg) {
        System.out.print(msg);
        return scanner.nextLine().trim();
    }

    private static int leerEntero(String msg) {
        while (true) {
            System.out.print(msg);
            try { return Integer.parseInt(scanner.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("  Ingrese un numero entero."); }
        }
    }
}
