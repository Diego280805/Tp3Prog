public class Demo {
    public static void main(String[] args) {
        Universidad u = new Universidad();

        u.agregarEstudiante(new Estudiante(1, "Ana"));
        u.agregarEstudiante(new Estudiante(2, "Luis"));
        u.agregarProfesor(new Profesor(10, "Profe Gómez"));

        u.registrarCambioNota(new CambioNota(1, 101, 6.0, 8.0, "2025-11-26"));
        u.registrarCambioNota(new CambioNota(2, 102, 7.0, 9.0, "2025-11-26"));
        System.out.println("Cambios registrados: " + u.contarCambiosRecursivo());

        CambioNota deshecho = u.deshacerUltimoCambioDeNota();
        System.out.println("Deshacer último cambio: " + deshecho);
        System.out.println("Cambios restantes: " + u.contarCambiosRecursivo());

        u.agregarSolicitudInscripcion(new SolicitudInscripcion("Ana", "Algoritmos", "2025-11-26"));
        u.agregarSolicitudInscripcion(new SolicitudInscripcion("Luis", "Estructuras", "2025-11-26"));

        System.out.println("Pendientes: " + u.cantidadSolicitudesPendientes());
        System.out.println("Siguiente: " + u.verSiguienteSolicitud());
        System.out.println("Procesado: " + u.procesarSiguienteSolicitud());
        System.out.println("Pendientes ahora: " + u.cantidadSolicitudesPendientes());

        u.vaciarSolicitudesRecursivo();
        System.out.println("Pendientes tras vaciar: " + u.cantidadSolicitudesPendientes());
    }
}
