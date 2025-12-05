package Pilas;

class Nodo {
    int dato;
    Nodo siguiente;

    Nodo(int dato) {
        this.dato = dato;
        this.siguiente = null;
    }
}


public class PilaLista {
    private Nodo tope;

    public PilaLista() {
        tope = null;
    }

    public boolean isEmpty() {
        return tope == null;
    }

    public void push(int dato) {
        Nodo nuevo = new Nodo(dato);
        nuevo.siguiente = tope;
        tope = nuevo;
    }

    public int pop() {
        if (isEmpty()) {
            throw new IllegalStateException("La pila está vacía");
        }
        int valor = tope.dato;
        tope = tope.siguiente;
        return valor;
    }

    public int top() {
        if (isEmpty()) {
            throw new IllegalStateException("La pila está vacía");
        }
        return tope.dato;
    }
}

