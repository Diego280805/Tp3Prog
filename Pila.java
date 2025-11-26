public class Pila {
    private ListaEnlazada lista;

    public Pila() {
        this.lista = new ListaEnlazada();
    }

    public void insertar(Object dato) {
        lista.agregarAlInicio(dato);
    }

    public Object quitar() {
        return lista.eliminarInicio();
    }

    public Object verTope() {
        return lista.verPrimero();
    }

    public boolean estaVacia() {
        return lista.estaVacia();
    }

    public int tamaño() {
        return lista.tamaño();
    }

    public ListaEnlazada getListaInterna() {
        return lista;
    }
}
