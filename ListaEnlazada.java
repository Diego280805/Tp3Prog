public class ListaEnlazada {
    private Nodo primero;
    private int tamaño;

    public ListaEnlazada() {
        this.primero = null;
        this.tamaño = 0;
    }

    public void agregarAlInicio(Object dato) {
        Nodo nuevo = new Nodo(dato);
        nuevo.siguiente = primero;
        primero = nuevo;
        tamaño++;
    }

    public void agregarAlFinal(Object dato) {
        Nodo nuevo = new Nodo(dato);
        if (primero == null) {
            primero = nuevo;
        } else {
            Nodo actual = primero;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
        tamaño++;
    }

    public Object eliminarInicio() {
        if (primero == null) return null;
        Object dato = primero.dato;
        primero = primero.siguiente;
        tamaño--;
        return dato;
    }

    public Object verPrimero() {
        return (primero != null) ? primero.dato : null;
    }

    public boolean estaVacia() {
        return primero == null;
    }

    public int tamaño() {
        return tamaño;
    }

    public Nodo getPrimero() {
        return primero;
    }

    public Object[] convertirAArray() {
        Object[] array = new Object[tamaño];
        Nodo actual = primero;
        int i = 0;
        while (actual != null) {
            array[i++] = actual.dato;
            actual = actual.siguiente;
        }
        return array;
    }

    public static ListaEnlazada convertirArrayALista(Object[] array) {
        ListaEnlazada lista = new ListaEnlazada();
        for (Object o : array) {
            lista.agregarAlFinal(o);
        }
        return lista;
    }
}
