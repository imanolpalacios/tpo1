package implementacion;

import java.util.ArrayList;
import java.util.List;
import tda.Dictionary5_8;

/**
 * Implementación dinámica del TDA Dictionary usando nodos doblemente enlazados.
 * Basada en la especificación de clase - utiliza estructura similar a DLinkedList.
 */
public class LinkedDictionary5_8 <K,V> implements Dictionary5_8 <K,V> {
    
    /**
     * Nodo para implementación doblemente enlazada.
     * Cada nodo contiene una clave y una lista de valores asociados.
     */
    private static class Node<K,V> {
        K key;
        List<V> values;
        Node<K,V> next;
        Node<K,V> prev;
        
        Node(K key, List<V> values, Node<K,V> prev, Node<K,V> next) {
            this.key = key;
            this.values = values;
            this.prev = prev;
            this.next = next;
        }
    }
    
    private Node<K,V> head;  // Referencia al primer nodo
    private Node<K,V> tail;  // Referencia al último nodo
    private int size;        // Cantidad de entradas (claves distintas)
    
    /**
     * Constructor: crea un diccionario vacío.
     */
    public LinkedDictionary5_8() {
        head = null;
        tail = null;
        size = 0;
    }
    
    @Override
    public int size() {
        return size;
    }
    
    @Override
    public boolean isEmpty() {
        return size == 0;
    }
    
    @Override
    public Iterable<V> get(K k) {
        if (k == null) {
            return new ArrayList<>();
        }
        
        Node<K,V> node = findNode(k);
        if (node != null) {
            return new ArrayList<>(node.values); // Copia defensiva
        }
        return new ArrayList<>(); // Colección vacía si no existe
    }
    
    @Override
    public void put(K k, V v) {
        if (k == null) {
            throw new IllegalArgumentException("La clave no puede ser null");
        }
        
        Node<K,V> node = findNode(k);
        if (node != null) {
            // La clave ya existe, agregar valor a la lista
            node.values.add(v);
        } else {
            // Nueva clave, crear nuevo nodo
            List<V> values = new ArrayList<>();
            values.add(v);
            addNode(k, values);
        }
    }
    
    @Override
    public Iterable<V> remove(K k) {
        if (k == null) {
            return new ArrayList<>();
        }
        
        Node<K,V> node = findNode(k);
        if (node != null) {
            List<V> removedValues = new ArrayList<>(node.values);
            removeNode(node);
            return removedValues;
        }
        return new ArrayList<>(); // Colección vacía si no existe
    }
    
    @Override
    public V remove(K k, V v) {
        if (k == null) {
            return null;
        }
        
        Node<K,V> node = findNode(k);
        if (node != null) {
            boolean removed = node.values.remove(v);
            if (removed) {
                // Si la lista de valores queda vacía, eliminar el nodo
                if (node.values.isEmpty()) {
                    removeNode(node);
                }
                return v;
            }
        }
        return null; // No se encontró el valor
    }
    
    @Override
    public List<K> keys() {
        List<K> keyList = new ArrayList<>();
        Node<K,V> current = head;
        while (current != null) {
            keyList.add(current.key);
            current = current.next;
        }
        return keyList;
    }
    
    @Override
    public List<Entry<K,V>> entries() {
        List<Entry<K,V>> entryList = new ArrayList<>();
        Node<K,V> current = head;
        while (current != null) {
            entryList.add(new Entry<>(current.key, new ArrayList<>(current.values)));
            current = current.next;
        }
        return entryList;
    }
    
    // ======== MÉTODOS AUXILIARES PRIVADOS ========
    
    /**
     * Busca un nodo por su clave usando recorrido lineal.
     * @param k la clave a buscar
     * @return el nodo que contiene la clave, o null si no existe
     */
    private Node<K,V> findNode(K k) {
        Node<K,V> current = head;
        while (current != null) {
            if (current.key.equals(k)) {
                return current;
            }
            current = current.next;
        }
        return null;
    }
    
    /**
     * Agrega un nuevo nodo al final de la lista doblemente enlazada.
     * @param key la clave del nuevo nodo
     * @param values la lista de valores inicial
     */
    private void addNode(K key, List<V> values) {
        Node<K,V> newNode = new Node<>(key, values, tail, null);
        
        if (tail != null) {
            tail.next = newNode;
        } else {
            head = newNode; // Lista estaba vacía
        }
        tail = newNode;
        size++;
    }
    
    /**
     * Elimina un nodo de la lista doblemente enlazada.
     * Maneja correctamente los enlaces prev y next.
     * @param node el nodo a eliminar
     */
    private void removeNode(Node<K,V> node) {
        if (node.prev != null) {
            node.prev.next = node.next;
        } else {
            head = node.next; // Era el primer nodo
        }
        
        if (node.next != null) {
            node.next.prev = node.prev;
        } else {
            tail = node.prev; // Era el último nodo
        }
        
        size--;
    }
}