package algoritmo;

import tda.Stack3_7;
import implementacion.LinkedStack3_7;
import java.util.Scanner;

/**
 * Ejercicio 7 - Clase 3
 * Algoritmo para validar paréntesis balanceados utilizando LinkedStack
 * 
 * Enunciado: Solicitar al usuario que ingrese una cadena de caracteres y validar 
 * si se cerraron todos los paréntesis que se abrieron utilizando una LinkedStack.
 */
public class ValidadorParentesis3_7 {
    
    /**
     * Algoritmo principal: Validar si los paréntesis están balanceados
     */
    public boolean validarParentesis(String cadena) {
        Stack3_7<Character> pila = new LinkedStack3_7<>();
        
        // Recorrer cada carácter de la cadena usando length() y charAt(i)
        for (int i = 0; i < cadena.length(); i++) {
            char caracter = cadena.charAt(i);
            
            if (caracter == '(') {
                // Si es paréntesis de apertura, lo apilamos
                pila.push(caracter);
            } 
            else if (caracter == ')') {
                // Si es paréntesis de cierre
                if (pila.isEmpty()) {
                    // No hay paréntesis de apertura correspondiente
                    return false;
                } else {
                    // Desapilamos el paréntesis de apertura correspondiente
                    pila.pop();
                }
            }
            // Los demás caracteres los ignoramos (no son paréntesis)
        }
        
        // Al final, la pila debe estar vacía para que sea válido
        return pila.isEmpty();
    }
    
    /**
     * Método main para solicitar entrada al usuario como pide el enunciado
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ValidadorParentesis3_7 validador = new ValidadorParentesis3_7();
        
        System.out.println("=== VALIDADOR DE PARÉNTESIS ===");
        System.out.println("Ingrese una cadena de caracteres para validar los paréntesis:");
        System.out.print("> ");
        
        String entrada = scanner.nextLine();
        boolean resultado = validador.validarParentesis(entrada);
        
        System.out.println("\nResultado:");
        if (resultado) {
            System.out.println("✅ VERDADERO - Los paréntesis están correctamente balanceados");
        } else {
            System.out.println("❌ FALSO - Los paréntesis NO están balanceados");
        }
        
        scanner.close();
    }
}