package tda;

/**
 * TDA Pila - Especificación según material de la materia
 * Interfaz que define las operaciones básicas de una pila genérica
 * @param <E> tipo de elementos almacenados en la pila
 */
public interface Stack3_7<E> {
    
    /**
     * Apila un elemento en el tope de la pila
     * @param item elemento a apilar
     */
    public void push(E item);
    
    /**
     * Desapila y retorna el elemento del tope de la pila
     * @return elemento del tope
     * @throws RuntimeException si la pila está vacía
     */
    public E pop();
    
    /**
     * Consulta el valor del primer elemento que se encuentra en el tope de la pila,
     * pero sin quitarlo
     * @return elemento del tope
     * @throws RuntimeException si la pila está vacía
     */
    public E top();
    
    /**
     * Consulta si la pila está o no vacía
     * @return true si está vacía, false en caso contrario
     */
    public boolean isEmpty();
    
    /**
     * Retorna la cantidad de elementos en la pila
     * @return tamaño de la pila
     */
    public int size();
}