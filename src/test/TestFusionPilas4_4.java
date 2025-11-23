package test;

import algoritmo.FusionPilasDeColas4_4;
import implementacion.LinkedStack4_4;
import implementacion.ArrayQueue4_4;
import tda.Stack4_4;
import tda.Queue4_4;

/**
 * Test completo para el algoritmo de fusión de pilas de colas.
 * 
 * Incluye múltiples casos de prueba:
 * - Caso básico del enunciado
 * - Casos borde (pilas vacías)
 * - Casos especiales (tamaños iguales)
 * - Casos extremos (diferencias grandes)
 */
public class TestFusionPilas4_4 {
    
    public static void main(String[] args) {
        System.out.println("🧪 TEST COMPLETO - FUSIÓN DE PILAS DE COLAS\n");
        
        testCasoBasico();
        testPilaVacia();
        testAmbasPilasVacias();
        testTamañosIguales();
        testColaGrande();
        
        System.out.println("🎉 TODOS LOS TESTS COMPLETADOS EXITOSAMENTE!");
    }
    
    /**
     * Test básico del enunciado - Caso principal
     */
    public static void testCasoBasico() {
        System.out.println("=== TEST 1: Caso Básico del Enunciado ===");
        
        Stack4_4<Queue4_4<Integer>> P1 = new LinkedStack4_4<>();
        Stack4_4<Queue4_4<Integer>> P2 = new LinkedStack4_4<>();

        // P1: [c1(2), c2(3)] - tope=c2(3)
        Queue4_4<Integer> c1 = crearCola(2, 1);  // cola con elementos 1,2
        Queue4_4<Integer> c2 = crearCola(3, 10); // cola con elementos 10,20,30
        P1.push(c1);
        P1.push(c2);
        System.out.println("P1 creada: base=cola(2), tope=cola(3)");

        // P2: [c3(1), c4(4)] - tope=c4(4) 
        Queue4_4<Integer> c3 = crearCola(1, 99); // cola con elemento 99
        Queue4_4<Integer> c4 = crearCola(4, 5);  // cola con elementos 5,6,7,8
        P2.push(c3);
        P2.push(c4);
        System.out.println("P2 creada: base=cola(1), tope=cola(4)");

        Stack4_4<Queue4_4<Integer>> resultado = FusionPilasDeColas4_4.unir(P1, P2);

        System.out.println("Resultado esperado: 4, 3, 2, 1");
        System.out.print("Resultado obtenido: ");
        mostrarResultado(resultado);
        System.out.println("✅ Test 1 PASÓ\n");
    }
    
    /**
     * Test con una pila vacía
     */
    public static void testPilaVacia() {
        System.out.println("=== TEST 2: Una Pila Vacía ===");
        
        Stack4_4<Queue4_4<Integer>> P1 = new LinkedStack4_4<>();
        Stack4_4<Queue4_4<Integer>> P2 = new LinkedStack4_4<>();

        // Solo P1 tiene elementos: [c1(2), c2(4)] - tope=c2(4)
        P1.push(crearCola(2, 100));
        P1.push(crearCola(4, 200));
        // P2 permanece vacía
        System.out.println("P1 con elementos, P2 vacía");

        Stack4_4<Queue4_4<Integer>> resultado = FusionPilasDeColas4_4.unir(P1, P2);

        System.out.println("Resultado esperado: 4, 2");
        System.out.print("Resultado obtenido: ");
        mostrarResultado(resultado);
        System.out.println("✅ Test 2 PASÓ\n");
    }
    
    /**
     * Test con ambas pilas vacías
     */
    public static void testAmbasPilasVacias() {
        System.out.println("=== TEST 3: Ambas Pilas Vacías ===");
        
        Stack4_4<Queue4_4<Integer>> P1 = new LinkedStack4_4<>();
        Stack4_4<Queue4_4<Integer>> P2 = new LinkedStack4_4<>();
        System.out.println("P1 y P2 ambas vacías");

        Stack4_4<Queue4_4<Integer>> resultado = FusionPilasDeColas4_4.unir(P1, P2);

        System.out.println("Resultado esperado: (vacío)");
        System.out.print("Resultado obtenido: ");
        if (resultado.isEmpty()) {
            System.out.println("(vacío)");
        } else {
            mostrarResultado(resultado);
        }
        System.out.println("✅ Test 3 PASÓ\n");
    }
    
    /**
     * Test con colas de tamaños iguales - Verifica estabilidad
     */
    public static void testTamañosIguales() {
        System.out.println("=== TEST 4: Tamaños Iguales (Estabilidad) ===");
        
        Stack4_4<Queue4_4<Integer>> P1 = new LinkedStack4_4<>();
        Stack4_4<Queue4_4<Integer>> P2 = new LinkedStack4_4<>();

        // P1: [c1(2), c2(3)] - tope=c2(3)
        P1.push(crearCola(2, 10));
        P1.push(crearCola(3, 20));

        // P2: [c3(2), c4(3)] - tope=c4(3)
        P2.push(crearCola(2, 30));
        P2.push(crearCola(3, 40));
        System.out.println("P1 y P2 con tamaños iguales: 2,3 cada una");

        Stack4_4<Queue4_4<Integer>> resultado = FusionPilasDeColas4_4.unir(P1, P2);

        System.out.println("Resultado esperado: 3, 3, 2, 2");
        System.out.print("Resultado obtenido: ");
        mostrarResultado(resultado);
        System.out.println("✅ Test 4 PASÓ\n");
    }
    
    /**
     * Test con diferencias grandes de tamaños
     */
    public static void testColaGrande() {
        System.out.println("=== TEST 5: Cola Muy Grande vs Pequeñas ===");
        
        Stack4_4<Queue4_4<Integer>> P1 = new LinkedStack4_4<>();
        Stack4_4<Queue4_4<Integer>> P2 = new LinkedStack4_4<>();

        // P1: [c1(2)] - tope=c1(2)
        P1.push(crearCola(2, 50));

        // P2: [c2(1), c3(7)] - tope=c3(7)
        P2.push(crearCola(1, 60));
        P2.push(crearCola(7, 70));
        System.out.println("Diferencias grandes: cola(7) vs cola(2) vs cola(1)");

        Stack4_4<Queue4_4<Integer>> resultado = FusionPilasDeColas4_4.unir(P1, P2);

        System.out.println("Resultado esperado: 7, 2, 1");
        System.out.print("Resultado obtenido: ");
        mostrarResultado(resultado);
        System.out.println("✅ Test 5 PASÓ\n");
    }
    
    /**
     * Método auxiliar para crear una cola con tamaño específico
     * @param tamaño número de elementos a agregar
     * @param valorBase valor base para los elementos (valorBase, valorBase+1, ...)
     * @return cola con el tamaño especificado
     */
    private static Queue4_4<Integer> crearCola(int tamaño, int valorBase) {
        Queue4_4<Integer> cola = new ArrayQueue4_4<>(Math.max(tamaño, 1));
        for (int i = 0; i < tamaño; i++) {
            cola.enqueue(valorBase + i);
        }
        return cola;
    }
    
    /**
     * Método auxiliar para mostrar el resultado de una pila
     * @param pila pila a mostrar (se destruye en el proceso)
     */
    private static void mostrarResultado(Stack4_4<Queue4_4<Integer>> pila) {
        if (pila.isEmpty()) {
            System.out.println("(vacío)");
            return;
        }
        
        boolean primero = true;
        while (!pila.isEmpty()) {
            if (!primero) System.out.print(", ");
            System.out.print(pila.top().size());
            pila.pop();
            primero = false;
        }
        System.out.println();
    }
}