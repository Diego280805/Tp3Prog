public class Universidad {
    private ListaEnlazada estudiantes = new ListaEnlazada();
    private ListaEnlazada profesores = new ListaEnlazada();
    private HistorialCambios historialCambios = new HistorialCambios();
    private GestorInscripciones gestorInscripciones = new GestorInscripciones();

    public void agregarEstudiante(Estudiante e) { estudiantes.agregarAlFinal(e); }
    public void agregarProfesor(Profesor p) { profesores.agregarAlFinal(p); }

    public void registrarCambioNota(CambioNota cambio) {
        historialCambios.registrarCambio(cambio);
    }

    public CambioNota deshacerUltimoCambioDeNota() {
        CambioNota cambio = historialCambios.deshacerUltimoCambio();
        return cambio;
    }

    public void agregarSolicitudInscripcion(SolicitudInscripcion s) {
        gestorInscripciones.agregarSolicitud(s);
    }

    public SolicitudInscripcion procesarSiguienteSolicitud() {
        return gestorInscripciones.procesarSiguienteSolicitud();
    }

    public SolicitudInscripcion verSiguienteSolicitud() {
        return gestorInscripciones.verSiguienteSolicitud();
    }

    public int cantidadSolicitudesPendientes() {
        return gestorInscripciones.cantidadSolicitudesPendientes();
    }

    public int contarCambiosRecursivo() {
        return historialCambios.contarElementosPilaRecursivo();
    }

    public void vaciarSolicitudesRecursivo() {
        gestorInscripciones.vaciarColaRecursivo();
    }

    public void generarReporteTareasPendientesPorEstudiante() {
        System.out.println("Reporte de tareas pendientes: (no implementado en esta selección)");
    }

    public void mostrarEstadisticasTurnosConsultaPorProfesor() {
        System.out.println("Estadísticas de turnos: (no implementado en esta selección)");
    }
}
