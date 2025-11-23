package implementacion;

/**
 * Clase Nodo genérica para estructuras enlazadas
 * Basada en la implementación vista en clase para Listas
 * @param <E> tipo de elemento que almacena el nodo
 */
public class Nodo3_7<E> {
    private E element;
    private Nodo3_7<E> next;
    
    /**
     * Constructor que inicializa el nodo con elemento y referencia al siguiente
     * @param element elemento a almacenar
     * @param next referencia al siguiente nodo
     */
    public Nodo3_7(E element, Nodo3_7<E> next) {
        this.element = element;
        this.next = next;
    }
    
    /**
     * Constructor que inicializa el nodo solo con elemento
     * @param element elemento a almacenar
     */
    public Nodo3_7(E element) {
        this.element = element;
        this.next = null;
    }
    
    /**
     * Constructor por defecto
     */
    public Nodo3_7() {
        this.element = null;
        this.next = null;
    }
    
    // Métodos getters
    
    /**
     * Obtiene el elemento almacenado en el nodo
     * @return elemento almacenado
     */
    public E getElement() {
        return element;
    }
    
    /**
     * Obtiene la referencia al siguiente nodo
     * @return referencia al siguiente nodo
     */
    public Nodo3_7<E> getNext() {
        return next;
    }
    
    // Métodos setters
    
    /**
     * Establece el elemento del nodo
     * @param element nuevo elemento
     */
    public void setElement(E element) {
        this.element = element;
    }
    
    /**
     * Establece la referencia al siguiente nodo
     * @param next nueva referencia al siguiente
     */
    public void setNext(Nodo3_7<E> next) {
        this.next = next;
    }
}