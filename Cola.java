public class Cola {
    private ListaEnlazada lista;
    private Nodo ultimo;

    public Cola() {
        this.lista = new ListaEnlazada();
        this.ultimo = null;
    }

    public void insertar(Object dato) {
        Nodo nuevo = new Nodo(dato);
        if (lista.getPrimero() == null) {
            lista.agregarAlInicio(dato);
            ultimo = lista.getPrimero();
        } else {

            ultimo.siguiente = nuevo;
            ultimo = nuevo;
            Object[] arr = lista.convertirAArray();
            lista = ListaEnlazada.convertirArrayALista(arr);
            lista.agregarAlFinal(dato);
            ultimo = obtenerUltimoNodo();
        }
    }

    private Nodo obtenerUltimoNodo() {
        Nodo actual = lista.getPrimero();
        Nodo prev = null;
        while (actual != null) {
            prev = actual;
            actual = actual.siguiente;
        }
        return prev;
    }

    public Object quitar() {
        Object dato = lista.eliminarInicio();
        if (lista.estaVacia()) {
            ultimo = null;
        }
        return dato;
    }

    public Object verPrimero() {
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
