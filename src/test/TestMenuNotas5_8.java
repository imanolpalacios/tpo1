package test;

import algoritmo.MenuNotas5_8;

/**
 * Clase de prueba para el sistema de gestión de notas estudiantiles.
 * Proporciona el punto de entrada principal para la aplicación.
 * 
 * Ejercicio 8: Extensión con estructuras dinámicas para cargar varios 
 * diccionarios simples y consolidarlos en un diccionario múltiple.
 */
public class TestMenuNotas5_8 {
    
    /**
     * Método principal que inicia la aplicación de gestión de notas.
     * 
     * @param args argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        System.out.println("=".repeat(60));
        System.out.println("    SISTEMA DE GESTIÓN DE NOTAS ESTUDIANTILES");
        System.out.println("    Ejercicio 8 - Estructuras Dinámicas");
        System.out.println("=".repeat(60));
        System.out.println("¡Bienvenido al sistema de gestión de notas!");
        System.out.println("\nEste sistema permite:");
        System.out.println("• Cargar mapeos de notas por materia");
        System.out.println("• Consolidar notas en un diccionario general");
        System.out.println("• Gestionar notas individuales de estudiantes");
        System.out.println("• Calcular promedios y generar reportes");
        System.out.println("\nImplementación:");
        System.out.println("• TDA Dictionary con estructuras dinámicas");
        System.out.println("• LinkedDictionary usando nodos doblemente enlazados");
        System.out.println("• Interfaz genérica <K,V> para reutilización");
        System.out.println("=".repeat(60));
        
        try {
            MenuNotas5_8.mostrarMenu();
        } catch (Exception e) {
            System.err.println("\nError inesperado en la aplicación: " + e.getMessage());
            e.printStackTrace();
        } finally {
            System.out.println("\n" + "=".repeat(60));
            System.out.println("¡Gracias por usar el sistema de gestión de notas!");
            System.out.println("Aplicación terminada correctamente.");
            System.out.println("=".repeat(60));
        }
    }
}