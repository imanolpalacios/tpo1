package test;

import algoritmo.ValidadorParentesis3_7;

public class testAlgoritmo3_7 {

    public static void main(String[] args) {
        ValidadorParentesis3_7 v = new ValidadorParentesis3_7();
        
        System.out.println("=== TESTING VALIDADOR DE PARÉNTESIS ===\n");
        
        // Casos del enunciado exacto
        testCaso(v, "Hola, (esto es (un ejemplo) correcto)", true, "Ejemplo 1 del enunciado");
        testCaso(v, "Hola, (esto es (un ejemplo) incorrecto porque falta cerrar un paréntesis", false, "Ejemplo 2 del enunciado");
        
        // Casos básicos
        testCaso(v, "((hola))", true, "Paréntesis anidados balanceados");
        testCaso(v, "()", true, "Par simple");
        testCaso(v, "", true, "Cadena vacía");
        testCaso(v, "hola mundo", true, "Sin paréntesis");
        
        // Casos de error
        testCaso(v, "((hola)", false, "Falta paréntesis de cierre");
        testCaso(v, "(hola))", false, "Paréntesis de cierre extra");
        testCaso(v, ")", false, "Solo paréntesis de cierre");
        testCaso(v, "(", false, "Solo paréntesis de apertura");
        testCaso(v, ")hola(", false, "Orden incorrecto");
        
        System.out.println("\n=== TESTING COMPLETADO ===");
    }
    
    /**
     * Método auxiliar para testing con verificación automática
     */
    private static void testCaso(ValidadorParentesis3_7 validador, String entrada, boolean esperado, String descripcion) {
        boolean resultado = validador.validarParentesis(entrada);
        String estado = (resultado == esperado) ? "✅ PASS" : "❌ FAIL";
        
        System.out.printf("%s - %s\n", estado, descripcion);
        System.out.printf("   Entrada: \"%s\"\n", entrada);
        System.out.printf("   Esperado: %s | Obtenido: %s\n\n", esperado, resultado);
    }
}