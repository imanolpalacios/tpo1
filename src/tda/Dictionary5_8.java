package tda;

import java.util.List;

/**
 * TDA Diccionario múltiple según especificación de clase.
 * Permite asociar múltiples valores a una misma clave.
 * 
 * @param <K> tipo de las claves
 * @param <V> tipo de los valores
 */
public interface Dictionary5_8<K,V> {
    
    /**
     * Retorna el número de claves en el diccionario.
     * @return cantidad de claves distintas
     */
    public int size();
    
    /**
     * Indica si el diccionario está vacío.
     * @return true si no tiene claves, false en caso contrario
     */
    public boolean isEmpty();
    
    /**
     * Retorna una colección iterable con todos los valores asociados a la clave k.
     * Si la clave no existe, retorna una colección vacía.
     * @param k la clave a buscar
     * @return colección de valores asociados a la clave
     */
    public Iterable<V> get(K k);
    
    /**
     * Agrega el valor v a la colección de valores asociados a la clave k.
     * Si la clave no existía, la crea.
     * @param k la clave
     * @param v el valor a agregar
     */
    public void put(K k, V v);
    
    /**
     * Elimina la clave k y todos sus valores asociados.
     * Retorna los valores que tenía asociados, o colección vacía si no existía.
     * @param k la clave a eliminar
     * @return colección de valores que tenía la clave eliminada
     */
    public Iterable<V> remove(K k);
    
    /**
     * Elimina un valor específico v de los valores asociados a la clave k.
     * Si después de eliminar el valor la clave queda sin valores, elimina la clave.
     * Retorna el valor eliminado, o null si no se encontró.
     * @param k la clave
     * @param v el valor a eliminar
     * @return el valor eliminado, o null si no se encontró
     */
    public V remove(K k, V v);
    
    /**
     * Retorna una lista con todas las claves del diccionario.
     * @return lista de claves
     */
    public List<K> keys();
    
    /**
     * Retorna una lista con todas las entradas del diccionario.
     * Cada entrada contiene una clave y una colección de valores.
     * @return lista de entradas
     */
    public List<Entry<K,V>> entries();
    
    /**
     * Clase interna para representar una entrada del diccionario.
     */
    public static class Entry<K,V> {
        private K key;
        private Iterable<V> values;
        
        public Entry(K key, Iterable<V> values) {
            this.key = key;
            this.values = values;
        }
        
        public K getKey() { 
            return key; 
        }
        
        public Iterable<V> getValues() { 
            return values; 
        }
        
        @Override
        public String toString() {
            return "(" + key + "," + values + ")";
        }
    }
}