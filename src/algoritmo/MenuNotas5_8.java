package algoritmo;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import implementacion.LinkedDictionary5_8;
import tda.Dictionary5_8;

/**
 * Clase principal que maneja el menú de opciones para el sistema de notas.
 * Implementa el Ejercicio 8: gestión de múltiples mapeos y diccionario general.
 */
public class MenuNotas5_8 {
    // Lista de mapeos individuales cargados temporalmente
    private static List<Dictionary5_8<Integer,Integer>> mapeos = new ArrayList<>();
    
    // Diccionario general donde se consolidan todos los mapeos
    private static Dictionary5_8<Integer,Integer> diccionarioGeneral = new LinkedDictionary5_8<>();

    /**
     * Método principal que muestra el menú y maneja las opciones del usuario.
     */
    public static void mostrarMenu() {
        try (Scanner sc = new Scanner(System.in)) {
            int opcion;

            do {
                System.out.println("\n===== MENÚ DE NOTAS =====");
                System.out.println("1. Cargar un mapeo con notas de una materia");
                System.out.println("2. Mostrar el último mapeo cargado");
                System.out.println("3. Agregar el último mapeo al Diccionario general");
                System.out.println("4. Agregar una nota para un DNI específico");
                System.out.println("5. Quitar una nota para un DNI específico");
                System.out.println("6. Quitar un alumno");
                System.out.println("7. Mostrar las notas de un alumno");
                System.out.println("8. Mostrar todos los alumnos");
                System.out.println("9. Mostrar todos los alumnos con su promedio");
                System.out.println("0. Salir");
                opcion = leerEntero(sc, "Seleccione una opción: ");

                switch (opcion) {
                    case 1 -> cargarMapeo(sc);
                    case 2 -> mostrarUltimoMapeo();
                    case 3 -> consolidarUltimoMapeo();
                    case 4 -> agregarNotaAlDiccionario(sc);
                    case 5 -> quitarNotaDelDiccionario(sc);
                    case 6 -> quitarAlumno(sc);
                    case 7 -> mostrarNotasAlumno(sc);
                    case 8 -> mostrarTodosLosAlumnos();
                    case 9 -> mostrarAlumnosConPromedio();
                    case 0 -> System.out.println("Saliendo...");
                    default -> System.out.println("Opción inválida. Por favor seleccione una opción entre 0-9.");
                }
            } while (opcion != 0);
        }
    }

    /**
     * Opción 1: Cargar un mapeo con notas de una materia.
     */
    private static void cargarMapeo(Scanner sc) {
        Dictionary5_8<Integer,Integer> nuevo = new LinkedDictionary5_8<>();
        System.out.println("Ingrese DNI y nota (DNI = 0 para terminar):");
        
        while (true) {
            int dni = leerDNI(sc, "DNI: ");
            if (dni == 0) break;
            
            int nota = leerNota(sc, "Nota (0-10): ");
            nuevo.put(dni, nota);
        }
        
        mapeos.add(nuevo);
        System.out.println("Mapeo cargado exitosamente.");
    }

    /**
     * Opción 2: Mostrar el último mapeo cargado.
     */
    private static void mostrarUltimoMapeo() {
        if (mapeos.isEmpty()) {
            System.out.println("No hay mapeos cargados.");
        } else {
            Dictionary5_8<Integer,Integer> ultimo = mapeos.get(mapeos.size() - 1);
            System.out.println("Último mapeo:");
            
            if (ultimo.isEmpty()) {
                System.out.println("El último mapeo está vacío.");
            } else {
                for (Dictionary5_8.Entry<Integer,Integer> entry : ultimo.entries()) {
                    System.out.println("DNI: " + entry.getKey() + " -> Notas: " + 
                                     iterableToList(entry.getValues()));
                }
            }
        }
    }

    /**
     * Opción 3: Agregar el último mapeo al diccionario general.
     */
    private static void consolidarUltimoMapeo() {
        if (mapeos.isEmpty()) {
            System.out.println("No hay mapeos para consolidar.");
        } else {
            Dictionary5_8<Integer,Integer> ultimo = mapeos.get(mapeos.size() - 1);
            
            boolean consolidado = false;
            for (Integer dni : ultimo.keys()) {
                for (Integer nota : ultimo.get(dni)) {
                    diccionarioGeneral.put(dni, nota);
                    consolidado = true;
                }
            }
            
            if (consolidado) {
                System.out.println("Último mapeo consolidado en el diccionario general.");
            } else {
                System.out.println("No se pudo consolidar el mapeo (puede estar vacío).");
            }
        }
    }

    /**
     * Opción 4: Agregar una nota para un DNI específico al diccionario general.
     */
    private static void agregarNotaAlDiccionario(Scanner sc) {
        int dni = leerDNI(sc, "DNI: ");
        if (dni <= 0) {
            System.out.println("DNI inválido.");
            return;
        }
        
        int nota = leerNota(sc, "Nota (0-10): ");
        diccionarioGeneral.put(dni, nota);
        System.out.println("Nota agregada exitosamente.");
    }

    /**
     * Opción 5: Quitar una nota específica de un DNI en el diccionario general.
     */
    private static void quitarNotaDelDiccionario(Scanner sc) {
        int dni = leerDNI(sc, "DNI: ");
        if (dni <= 0) {
            System.out.println("DNI inválido.");
            return;
        }
        
        List<Integer> notasActuales = iterableToList(diccionarioGeneral.get(dni));
        if (notasActuales.isEmpty()) {
            System.out.println("El alumno con DNI " + dni + " no tiene notas registradas.");
            return;
        }
        
        System.out.println("Notas actuales: " + notasActuales);
        int nota = leerNota(sc, "Nota a quitar (0-10): ");
        
        Integer removedValue = diccionarioGeneral.remove(dni, nota);
        if (removedValue != null) {
            System.out.println("Nota quitada exitosamente.");
        } else {
            System.out.println("La nota " + nota + " no existe para este alumno.");
        }
    }

    /**
     * Opción 6: Quitar un alumno completamente del diccionario general.
     */
    private static void quitarAlumno(Scanner sc) {
        int dni = leerDNI(sc, "DNI del alumno a quitar: ");
        if (dni <= 0) {
            System.out.println("DNI inválido.");
            return;
        }
        
        Iterable<Integer> removedValues = diccionarioGeneral.remove(dni);
        List<Integer> removedList = iterableToList(removedValues);
        
        if (removedList.isEmpty()) {
            System.out.println("El alumno con DNI " + dni + " no existe en el diccionario.");
        } else {
            System.out.println("Alumno quitado exitosamente.");
        }
    }

    /**
     * Opción 7: Mostrar las notas de un alumno específico.
     */
    private static void mostrarNotasAlumno(Scanner sc) {
        int dni = leerDNI(sc, "DNI: ");
        if (dni <= 0) {
            System.out.println("DNI inválido.");
            return;
        }
        
        List<Integer> notas = iterableToList(diccionarioGeneral.get(dni));
        if (notas.isEmpty()) {
            System.out.println("El alumno con DNI " + dni + " no tiene notas registradas.");
        } else {
            System.out.println("Notas del alumno " + dni + ": " + notas);
            double promedio = calcularPromedio(notas);
            System.out.println("Promedio: " + String.format("%.2f", promedio));
        }
    }

    /**
     * Opción 8: Mostrar todos los alumnos y sus notas.
     */
    private static void mostrarTodosLosAlumnos() {
        if (diccionarioGeneral.isEmpty()) {
            System.out.println("No hay alumnos registrados en el diccionario general.");
        } else {
            System.out.println("Todos los alumnos:");
            for (Dictionary5_8.Entry<Integer,Integer> entry : diccionarioGeneral.entries()) {
                System.out.println("DNI: " + entry.getKey() + " -> Notas: " + 
                                 iterableToList(entry.getValues()));
            }
        }
    }

    /**
     * Opción 9: Mostrar todos los alumnos con sus notas y promedios.
     */
    private static void mostrarAlumnosConPromedio() {
        if (diccionarioGeneral.isEmpty()) {
            System.out.println("No hay alumnos registrados en el diccionario general.");
        } else {
            System.out.println("Alumnos con promedio:");
            for (Dictionary5_8.Entry<Integer,Integer> entry : diccionarioGeneral.entries()) {
                List<Integer> notas = iterableToList(entry.getValues());
                double promedio = calcularPromedio(notas);
                System.out.println("DNI: " + entry.getKey() + " -> Notas: " + notas + 
                                 " | Promedio: " + String.format("%.2f", promedio));
            }
        }
    }

    // ======== MÉTODOS AUXILIARES ========
    
    /**
     * Convierte un Iterable a List para facilitar la manipulación.
     */
    private static List<Integer> iterableToList(Iterable<Integer> iterable) {
        List<Integer> list = new ArrayList<>();
        for (Integer item : iterable) {
            list.add(item);
        }
        return list;
    }

    /**
     * Calcula el promedio de una lista de notas.
     */
    private static double calcularPromedio(List<Integer> notas) {
        if (notas.isEmpty()) return 0.0;
        int suma = 0;
        for (int nota : notas) {
            suma += nota;
        }
        return (double) suma / notas.size();
    }

    /**
     * Lee un entero validando la entrada.
     */
    private static int leerEntero(Scanner sc, String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return sc.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Por favor ingrese un número válido.");
                sc.nextLine(); // Limpiar buffer
            }
        }
    }

    /**
     * Lee y valida un DNI (permite 0 como código de salida).
     */
    private static int leerDNI(Scanner sc, String mensaje) {
        while (true) {
            int dni = leerEntero(sc, mensaje);
            if (dni == 0) return dni; // Permitir 0 como código de salida
            if (dni > 0 && dni <= 99999999) { // DNI argentino válido
                return dni;
            }
            System.out.println("DNI inválido. Debe ser un número positivo de hasta 8 dígitos (o 0 para salir).");
        }
    }

    /**
     * Lee y valida una nota entre 0 y 10.
     */
    private static int leerNota(Scanner sc, String mensaje) {
        while (true) {
            int nota = leerEntero(sc, mensaje);
            if (nota >= 0 && nota <= 10) {
                return nota;
            }
            System.out.println("La nota debe estar entre 0 y 10.");
        }
    }
}