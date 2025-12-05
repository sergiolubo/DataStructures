class Nodo:
    def __init__(self, dato):
        self.dato = dato
        self.siguiente = None

class PilaLista:
    def __init__(self):
        self.tope = None

    def is_empty(self):
        return self.tope is None

    def push(self, dato):
        nuevo = Nodo(dato)
        nuevo.siguiente = self.tope
        self.tope = nuevo

    def pop(self):
        if self.is_empty():
            raise Exception("La pila está vacía")
        valor = self.tope.dato
        self.tope = self.tope.siguiente
        return valor

    def top(self):
        if self.is_empty():
            raise Exception("La pila está vacía")
        return self.tope.dato

