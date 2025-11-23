package algoritmo;

import tda.Stack4_4;
import tda.Queue4_4;
import implementacion.LinkedStack4_4;

/**
 * Clase que implementa la fusión de dos pilas de colas de enteros.
 * 
 * Problema: Dadas dos pilas P1 y P2 de colas ordenadas por tamaño 
 * (menor a mayor, con el mayor en el tope), unir ambas en una nueva 
 * pila Pout manteniendo el mismo orden.
 * 
 * Restricción: Usar exclusivamente operaciones TDA.
 */
public class FusionPilasDeColas4_4 {

    /**
     * Une dos pilas de colas en una nueva pila ordenada por tamaño.
     * 
     * Algoritmo de 2 pasos:
     * 1. Merge ordenado: Compara topes y toma el de mayor tamaño
     * 2. Inversión: Invierte el resultado para mantener orden correcto
     * 
     * Precondiciones:
     * - P1 y P2 están ordenadas por tamaño (menor en base, mayor en tope)
     * - Las colas no deben ser null
     * 
     * Postcondiciones:
     * - P1 y P2 quedan vacías (algoritmo destructivo)
     * - Pout contiene todas las colas ordenadas por tamaño
     * 
     * Complejidad: O(n) tiempo, O(n) espacio donde n = |P1| + |P2|
     * 
     * @param P1 primera pila de colas (se vacía durante el proceso)
     * @param P2 segunda pila de colas (se vacía durante el proceso)
     * @return nueva pila con todas las colas ordenadas por tamaño
     */
    public static Stack4_4<Queue4_4<Integer>> unir(Stack4_4<Queue4_4<Integer>> P1,
                                                    Stack4_4<Queue4_4<Integer>> P2) {
        
        // Pila auxiliar para el merge
        Stack4_4<Queue4_4<Integer>> aux = new LinkedStack4_4<>();
        
        // Pila resultado
        Stack4_4<Queue4_4<Integer>> Pout = new LinkedStack4_4<>();

        // PASO 1: Merge ordenado en pila auxiliar
        // Compara los topes de P1 y P2, toma el de mayor tamaño
        while (!P1.isEmpty() || !P2.isEmpty()) {
            if (P1.isEmpty()) {
                // Solo quedan elementos en P2
                aux.push(P2.pop());
            } else if (P2.isEmpty()) {
                // Solo quedan elementos en P1
                aux.push(P1.pop());
            } else {
                // Ambas pilas tienen elementos, compara tamaños
                if (P1.top().size() >= P2.top().size()) {
                    aux.push(P1.pop());
                } else {
                    aux.push(P2.pop());
                }
            }
        }

        // PASO 2: Inversión para obtener orden correcto
        // aux tiene elementos ordenados pero invertidos
        // Esta inversión restaura el orden: base=menor, tope=mayor
        while (!aux.isEmpty()) {
            Pout.push(aux.pop());
        }

        return Pout;
    }
    
    /**
     * Método auxiliar para mostrar el contenido de una pila de colas
     * (Útil para debugging, pero destruye la pila)
     * 
     * @param pila pila a mostrar
     */
    public static void mostrarPila(Stack4_4<Queue4_4<Integer>> pila) {
        System.out.println("Contenido de la pila (de tope a base):");
        while (!pila.isEmpty()) {
            Queue4_4<Integer> cola = pila.pop();
            System.out.println("  Cola de tamaño: " + cola.size());
        }
    }
}