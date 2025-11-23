package implementacion;

import tda.Stack3_7;

/**
 * Implementación de Stack usando una lista enlazada de nodos (PilaEnlazada)
 * Ejercicio 3 - Clase 3: Utiliza la clase Nodo para implementar LinkedStack
 * con operaciones dinámicas según lo explicado en clase
 * @param <E> tipo de elementos almacenados en la pila
 */
public class LinkedStack3_7<E> implements Stack3_7<E> {
    
    private Nodo3_7<E> top;  // Puntero "origen" al tope de la pila
    private int size;     // Variable con el tamaño para facilitar el recorrido
    
    /**
     * Constructor - inicializa una pila vacía
     * Si la lista está vacía, será un puntero null
     */
    public LinkedStack3_7() {
        this.top = null;
        this.size = 0;
    }
    
    /**
     * Para agregar un nodo (push), se lo crea, y se agrega al comienzo 
     * de la cadena (inserción al principio)
     * @param item elemento a apilar
     */
    @Override
    public void push(E item) {
        // Crear nuevo nodo y ponerlo al principio de la cadena
        Nodo3_7<E> nuevoNodo = new Nodo3_7<E>(item, top);
        top = nuevoNodo;
        size++;
    }
    
    /**
     * Para eliminar un nodo (pop), simplemente se elimina el primer nodo,
     * dejando el puntero apuntando al segundo, si es que existe
     * @return elemento del tope
     * @throws RuntimeException si la pila está vacía
     */
    @Override
    public E pop() {
        if (isEmpty()) {
            throw new RuntimeException("La pila está vacía");
        }
        
        E elemento = top.getElement();
        top = top.getNext();  // El tope ahora apunta al siguiente
        size--;
        return elemento;
    }
    
    /**
     * Consulta el valor del primer elemento que se encuentra en el tope de la pila,
     * pero sin quitarlo (top/peek)
     * @return elemento del tope
     * @throws RuntimeException si la pila está vacía
     */
    @Override
    public E top() {
        if (isEmpty()) {
            throw new RuntimeException("La pila está vacía");
        }
        return top.getElement();
    }
    
    /**
     * Consulta si la pila está o no vacía (pilaVacia/isEmpty)
     * @return true si está vacía
     */
    @Override
    public boolean isEmpty() {
        return top == null;
    }
    
    /**
     * Retorna el tamaño de la pila
     * Variable guardada para facilitar el recorrido
     * @return cantidad de elementos
     */
    @Override
    public int size() {
        return size;
    }
}