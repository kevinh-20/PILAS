package ec.edu.espoch.stack;

public class Pila {

    private Nodo cima;
    private int tamaño;

    public Pila() {
        this.cima = null;
        this.tamaño = 0;

    }
//metodo pra agregar un elemneto a la pila (push)

    public void push(int dato) {
        Nodo nuevoNodo = new Nodo(dato);
        nuevoNodo.siguiente = cima;//el nuevo nodo apunta al espacio vacio
        cima = nuevoNodo;//la cima ahora es el nuevo nodo
        tamaño++;
    }

    //metodo para remover el elemento de la cima
    public int pop() {

        int dato = cima.getDato();//obtener el dato de la cima
        cima = cima.siguiente;//la cima es la siguiente
        tamaño--;

        return dato;
    }

    //mostrar el ultimo elemento
    public int peek() {
        return cima.getDato();

    }

    //metodo para verifficar si la fila esta vacia
    public boolean isEmpty() {
        return cima == null;

    }

    //metodo para obtener el tamaño de la pila 
    public int getTamaño() {
        return tamaño;

    }

    public void mostrarElementos() {
        //recorrer la pila hasta llegar al final(null)
        Nodo actual = cima;
        System.out.println("Elementos en la pila: ");
        while (actual != null) {
            System.out.println(actual.getDato());//imprimir
            actual = actual.siguiente;//moverse al siguiente nodo en la pila 
        }
    }
}
