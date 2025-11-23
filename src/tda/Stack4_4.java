package tda;

/**
 * TDA Pila - Estructura LIFO (Last In, First Out)
 * 
 * Especifica las operaciones básicas para manipular una pila:
 * - Apilar (push)
 * - Desapilar (pop) 
 * - Consultar tope (top)
 * - Verificar si está vacía (isEmpty)
 * - Obtener tamaño (size)
 * 
 * @param <E> Tipo de elementos que almacena la pila
 */
public interface Stack4_4<E> {
    
    /**
     * Apila un elemento en el tope de la pila
     * @param item elemento a apilar
     */
    void push(E item);
    
    /**
     * Desapila y retorna el elemento del tope
     * @return elemento del tope
     * @throws IllegalStateException si la pila está vacía
     */
    E pop();
    
    /**
     * Consulta el elemento del tope sin removerlo
     * @return elemento del tope
     * @throws IllegalStateException si la pila está vacía
     */
    E top();
    
    /**
     * Verifica si la pila está vacía
     * @return true si está vacía, false en caso contrario
     */
    boolean isEmpty();
    
    /**
     * Obtiene la cantidad de elementos en la pila
     * @return número de elementos
     */
    int size();
}