package tda;

/**
 * TDA Cola - Estructura FIFO (First In, First Out)
 * 
 * Especifica las operaciones básicas para manipular una cola:
 * - Encolar (enqueue) - agregar al final
 * - Desencolar (dequeue) - quitar del frente
 * - Consultar frente (front)
 * - Verificar si está vacía (isEmpty)
 * - Obtener tamaño (size)
 * 
 * @param <E> Tipo de elementos que almacena la cola
 */
public interface Queue4_4<E> {
    
    /**
     * Encola un elemento al final de la cola
     * @param e elemento a encolar
     * @throws IllegalStateException si la cola está llena (implementaciones con capacidad fija)
     */
    void enqueue(E e);
    
    /**
     * Desencola y retorna el elemento del frente
     * @return elemento del frente
     * @throws IllegalStateException si la cola está vacía
     */
    E dequeue();
    
    /**
     * Consulta el elemento del frente sin removerlo
     * @return elemento del frente
     * @throws IllegalStateException si la cola está vacía
     */
    E front();
    
    /**
     * Verifica si la cola está vacía
     * @return true si está vacía, false en caso contrario
     */
    boolean isEmpty();
    
    /**
     * Obtiene la cantidad de elementos en la cola
     * @return número de elementos
     */
    int size();
}