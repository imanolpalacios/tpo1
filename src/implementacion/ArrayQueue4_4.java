package implementacion;

import tda.Queue4_4;

/**
 * Implementación de Cola usando Arreglo Circular
 * 
 * Características:
 * - Capacidad fija definida en construcción
 * - Usa índices front y rear que "dan la vuelta" (circular)
 * - Reutiliza espacios liberados por dequeue
 * - Operaciones enqueue/dequeue en O(1)
 * 
 * @param <E> Tipo de elementos que almacena la cola
 */
@SuppressWarnings("unchecked")
public class ArrayQueue4_4<E> implements Queue4_4<E> {
    private E[] data;        // Arreglo para almacenar elementos
    private int front;       // Índice del primer elemento
    private int rear;        // Índice donde insertar el próximo elemento
    private int size;        // Contador de elementos actuales

    /**
     * Constructor - crea una cola con capacidad específica
     * @param capacity capacidad máxima de la cola
     */
    public ArrayQueue4_4(int capacity) {
        data = (E[]) new Object[capacity];
        front = rear = size = 0;
    }

    /**
     * Encola un elemento al final de la cola
     * @param e elemento a encolar
     * @throws IllegalStateException si la cola está llena
     */
    public void enqueue(E e) {
        if (size == data.length) {
            throw new IllegalStateException("Cola llena");
        }
        data[rear] = e;
        rear = (rear + 1) % data.length;  // Arreglo circular
        size++;
    }

    /**
     * Desencola el elemento del frente
     * @return elemento desencolado
     * @throws IllegalStateException si la cola está vacía
     */
    public E dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Cola vacía");
        }
        E elem = data[front];
        data[front] = null;  // Libera referencia para GC
        front = (front + 1) % data.length;  // Arreglo circular
        size--;
        return elem;
    }

    /**
     * Consulta el elemento del frente sin removerlo
     * @return elemento del frente
     * @throws IllegalStateException si la cola está vacía
     */
    public E front() {
        if (isEmpty()) {
            throw new IllegalStateException("Cola vacía");
        }
        return data[front];
    }

    /**
     * Verifica si la cola está vacía
     * @return true si está vacía
     */
    public boolean isEmpty() { 
        return size == 0; 
    }
    
    /**
     * Obtiene el número de elementos en la cola
     * @return cantidad de elementos
     */
    public int size() { 
        return size; 
    }
}