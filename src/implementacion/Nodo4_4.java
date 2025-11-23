package implementacion;

/**
 * Clase auxiliar para implementar estructuras de datos dinámicas
 * con listas enlazadas.
 * 
 * Cada nodo contiene:
 * - Un elemento de tipo genérico E
 * - Una referencia al siguiente nodo
 * 
 * @param <E> Tipo de elemento que almacena el nodo
 */
class Nodo4_4<E> {
    E elem;              // Elemento almacenado en el nodo
    Nodo4_4<E> next;     // Referencia al siguiente nodo
    
    /**
     * Constructor del nodo
     * @param e elemento a almacenar
     * @param n referencia al siguiente nodo
     */
    Nodo4_4(E e, Nodo4_4<E> n) { 
        elem = e; 
        next = n; 
    }
}