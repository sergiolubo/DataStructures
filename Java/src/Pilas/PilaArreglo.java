package Pilas;

public class PilaArreglo {
    private int[] elementos;
    private int tope;

    public PilaArreglo(int capacidad) {
        elementos = new int[capacidad];
        tope = -1; // indica pila vacía
    }

    public boolean isEmpty() {
        return tope == -1;
    }

    public boolean isFull() {
        return tope == elementos.length - 1;
    }

    public void push(int dato) {
        if (isFull()) {
            throw new IllegalStateException("La pila está llena");
        }
        tope++;
        elementos[tope] = dato;
    }

    public int pop() {
        if (isEmpty()) {
            throw new IllegalStateException("La pila está vacía");
        }
        int valor = elementos[tope];
        tope--;
        return valor;
    }

    public int top() {
        if (isEmpty()) {
            throw new IllegalStateException("La pila está vacía");
        }
        return elementos[tope];
    }
}

