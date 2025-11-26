public class GestorInscripciones {
    private Cola solicitudesPendientes = new Cola();

    public void agregarSolicitud(SolicitudInscripcion solicitud) {
        solicitudesPendientes.insertar(solicitud);
    }

    public SolicitudInscripcion verSiguienteSolicitud() {
        Object o = solicitudesPendientes.verPrimero();
        return (o != null) ? (SolicitudInscripcion) o : null;
    }

    public SolicitudInscripcion procesarSiguienteSolicitud() {
        Object o = solicitudesPendientes.quitar();
        return (o != null) ? (SolicitudInscripcion) o : null;
    }

    public int cantidadSolicitudesPendientes() {
        return solicitudesPendientes.tamaño();
    }

    public void vaciarColaRecursivo() {
        vaciarRec(solicitudesPendientes);
    }

    private void vaciarRec(Cola c) {
        if (c.estaVacia()) return;
        Object o = c.quitar();
        vaciarRec(c);
    }
}
