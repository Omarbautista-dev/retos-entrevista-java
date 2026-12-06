package entrevista.nivel2;

import entrevista.TestRunner;

/**
 * RETO 08 - Valid Parentheses (Intermedio)
 *
 * Dada una cadena que contiene solo los caracteres '(', ')', '{', '}', '[' y ']',
 * determina si los paréntesis están correctamente cerrados y anidados.
 *
 * Ejemplos:
 *  isValid("()")       -> true
 *  isValid("()[]{}")   -> true
 *  isValid("(]")       -> false
 *  isValid("([)]")     -> false
 *  isValid("{[]}")     -> true
 *
 * Pistas:
 *  - Usa una pila (Stack o Deque).
 *  - Al abrir, apila el cierre esperado o el símbolo de apertura.
 *  - Al cerrar, verifica que coincida con la cima.
 *  - Al final, la pila debe quedar vacía.
 *
 * Preguntas típicas de entrevista:
 *  - ¿Qué pasa con una cadena vacía?
 *  - ¿Cómo adaptarías la solución para otros pares de símbolos?
 */
public class Reto08_ValidParentheses {

    public static boolean isValid(String s) {
        // TODO: implementa tu solución aquí.
        return false;
    }

    public static void main(String[] args) {
        System.out.println("Reto 08 - Valid Parentheses");

        TestRunner.assertEquals("par simple", true, isValid("()"));
        TestRunner.assertEquals("varios pares", true, isValid("()[]{}"));
        TestRunner.assertEquals("cierre incorrecto", false, isValid("(]"));
        TestRunner.assertEquals("anidación incorrecta", false, isValid("([)]"));
        TestRunner.assertEquals("anidación correcta", true, isValid("{[]}"));
        TestRunner.assertEquals("cadena vacía", true, isValid(""));
        TestRunner.assertEquals("solo apertura", false, isValid("("));
        TestRunner.assertEquals("solo cierre", false, isValid("}"));

        TestRunner.report();
    }
}
