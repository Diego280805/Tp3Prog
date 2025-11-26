public class SolicitudInscripcion {
    private String estudiante;
    private String materia;
    private String fechaSolicitud;
    private String estado;

    public SolicitudInscripcion(String estudiante, String materia, String fechaSolicitud) {
        this.estudiante = estudiante;
        this.materia = materia;
        this.fechaSolicitud = fechaSolicitud;
        this.estado = "pendiente";
    }

    public String getEstudiante() { return estudiante; }
    public String getMateria() { return materia; }
    public String getFechaSolicitud() { return fechaSolicitud; }
    public String getEstado() { return estado; }

    public void aprobar() { this.estado = "aprobada"; }
    public void rechazar() { this.estado = "rechazada"; }

    @Override
    public String toString() {
        return "SolicitudInscripcion{" +
                "estudiante='" + estudiante + '\'' +
                ", materia='" + materia + '\'' +
                ", fechaSolicitud='" + fechaSolicitud + '\'' +
                ", estado='" + estado + '\'' +
                '}';
    }
}
