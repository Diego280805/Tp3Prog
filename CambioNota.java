public class CambioNota {
    private int estudianteId;
    private int materiaId;
    private double notaAnterior;
    private double notaNueva;
    private String fecha;

    public CambioNota(int estudianteId, int materiaId, double notaAnterior, double notaNueva, String fecha) {
        this.estudianteId = estudianteId;
        this.materiaId = materiaId;
        this.notaAnterior = notaAnterior;
        this.notaNueva = notaNueva;
        this.fecha = fecha;
    }

    public int getEstudianteId() { return estudianteId; }
    public int getMateriaId() { return materiaId; }
    public double getNotaAnterior() { return notaAnterior; }
    public double getNotaNueva() { return notaNueva; }
    public String getFecha() { return fecha; }

    @Override
    public String toString() {
        return "CambioNota{" +
                "estudianteId=" + estudianteId +
                ", materiaId=" + materiaId +
                ", notaAnterior=" + notaAnterior +
                ", notaNueva=" + notaNueva +
                ", fecha='" + fecha + '\'' +
                '}';
    }
}
