package implementacion;

import tda.Stack4_4;

/**
 * Implementación de Pila usando Lista Enlazada
 * 
 * Características:
 * - Crecimiento dinámico (no tiene límite de capacidad)
 * - El tope de la pila es el primer nodo de la lista
 * - Operaciones push/pop en O(1)
 * 
 * @param <E> Tipo de elementos que almacena la pila
 */
public class LinkedStack4_4<E> implements Stack4_4<E> {
    private Nodo4_4<E> top;  // Referencia al nodo tope
    private int size;        // Contador de elementos
    
    /**
     * Constructor - crea una pila vacía
     */
    public LinkedStack4_4() {
        top = null;
        size = 0;
    }

    /**
     * Apila un elemento creando un nuevo nodo en el tope
     * @param item elemento a apilar
     */
    public void push(E item) {
        top = new Nodo4_4<>(item, top);
        size++;
    }

    /**
     * Desapila el elemento del tope
     * @return elemento desapilado
     * @throws IllegalStateException si la pila está vacía
     */
    public E pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Pila vacía");
        }
        E e = top.elem;
        top = top.next;
        size--;
        return e;
    }

    /**
     * Consulta el elemento del tope sin removerlo
     * @return elemento del tope
     * @throws IllegalStateException si la pila está vacía
     */
    public E top() {
        if (isEmpty()) {
            throw new IllegalStateException("Pila vacía");
        }
        return top.elem;
    }

    /**
     * Verifica si la pila está vacía
     * @return true si está vacía
     */
    public boolean isEmpty() { 
        return size == 0; 
    }
    
    /**
     * Obtiene el número de elementos en la pila
     * @return cantidad de elementos
     */
    public int size() { 
        return size; 
    }
}