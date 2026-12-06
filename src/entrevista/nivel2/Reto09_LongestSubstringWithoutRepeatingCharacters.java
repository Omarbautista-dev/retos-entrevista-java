package entrevista.nivel2;

import entrevista.TestRunner;

/**
 * RETO 09 - Longest Substring Without Repeating Characters (Intermedio)
 *
 * Dada una cadena s, encuentra la longitud de la subcadena más larga que no
 * tenga caracteres repetidos.
 *
 * Ejemplos:
 *  lengthOfLongestSubstring("abcabcbb") -> 3   ("abc")
 *  lengthOfLongestSubstring("bbbbb")    -> 1   ("b")
 *  lengthOfLongestSubstring("pwwkew")   -> 3   ("wke")
 *  lengthOfLongestSubstring("")         -> 0
 *
 * Pistas:
 *  - Ventana deslizante con dos punteros.
 *  - Un HashMap o un arreglo guarda la última posición vista de cada carácter.
 *  - Cuando encuentras un repetido, mueve el inicio de la ventana a la
 *    posición siguiente a la última aparición.
 *  - Objetivo: O(n).
 *
 * Preguntas típicas de entrevista:
 *  - ¿Por qué no basta con reiniciar la ventana al encontrar un repetido?
 *  - ¿Cómo funciona con caracteres Unicode?
 */
public class Reto09_LongestSubstringWithoutRepeatingCharacters {

    public static int lengthOfLongestSubstring(String s) {
        // TODO: implementa tu solución aquí.
        return 0;
    }

    public static void main(String[] args) {
        System.out.println("Reto 09 - Longest Substring Without Repeating Characters");

        TestRunner.assertEquals("caso clásico", 3, lengthOfLongestSubstring("abcabcbb"));
        TestRunner.assertEquals("todos repetidos", 1, lengthOfLongestSubstring("bbbbb"));
        TestRunner.assertEquals("subcadena en medio", 3, lengthOfLongestSubstring("pwwkew"));
        TestRunner.assertEquals("cadena vacía", 0, lengthOfLongestSubstring(""));
        TestRunner.assertEquals("un espacio", 1, lengthOfLongestSubstring(" "));
        TestRunner.assertEquals("repetido no contiguo", 3, lengthOfLongestSubstring("dvdf"));
        TestRunner.assertEquals("ventana que retrocede", 2, lengthOfLongestSubstring("abba"));

        TestRunner.report();
    }
}
