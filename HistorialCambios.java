public class HistorialCambios {
    private Pila historial = new Pila();

    public void registrarCambio(CambioNota cambio) {
        historial.insertar(cambio);
    }

    public CambioNota deshacerUltimoCambio() {
        Object o = historial.quitar();
        return (o != null) ? (CambioNota) o : null;
    }

    public int cantidadCambios() {
        return historial.tamaño();
    }

    public int contarElementosPilaRecursivo() {
        return contarRec(historial);
    }

    private int contarRec(Pila p) {
        if (p.estaVacia()) return 0;
        Object top = p.quitar();
        int count = 1 + contarRec(p);
        p.insertar(top);
        return count;
    }
}
