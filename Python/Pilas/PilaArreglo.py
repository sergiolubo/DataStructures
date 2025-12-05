class PilaArreglo:
    def __init__(self, capacidad):
        self.elementos = [None] * capacidad
        self.tope = -1

    def is_empty(self):
        return self.tope == -1

    def is_full(self):
        return self.tope == len(self.elementos) - 1

    def push(self, dato):
        if self.is_full():
            raise Exception("La pila está llena")
        self.tope += 1
        self.elementos[self.tope] = dato

    def pop(self):
        if self.is_empty():
            raise Exception("La pila está vacía")
        valor = self.elementos[self.tope]
        self.tope -= 1
        return valor

    def top(self):
        if self.is_empty():
            raise Exception("La pila está vacía")
        return self.elementos[self.tope]

