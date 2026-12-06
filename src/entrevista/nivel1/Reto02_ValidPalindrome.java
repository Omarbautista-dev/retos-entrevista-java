package entrevista.nivel1;

import entrevista.TestRunner;

/**
 * RETO 02 - Valid Palindrome (Fácil)
 *
 * Determina si una cadena es un palíndromo considerando solo letras y números,
 * e ignorando mayúsculas/minúsculas.
 *
 * Ejemplos:
 *  isPalindrome("A man, a plan, a canal: Panama") -> true
 *  isPalindrome("race a car")                     -> false
 *  isPalindrome(" ")                              -> true
 *  isPalindrome("0P")                             -> false
 *
 * Pistas:
 *  - Dos punteros: uno al inicio y otro al final.
 *  - Avanza el puntero hasta encontrar un carácter alfanumérico.
 *  - Character.isLetterOrDigit y Character.toLowerCase te ayudan.
 *
 * Preguntas típicas de entrevista:
 *  - ¿Cuál es la complejidad espacial de tu solución?
 *  - ¿Cómo la harías sin crear una cadena nueva?
 */
public class Reto02_ValidPalindrome {

    public static boolean isPalindrome(String s) {
        // TODO: implementa tu solución aquí.
        return false;
    }

    public static void main(String[] args) {
        System.out.println("Reto 02 - Valid Palindrome");

        TestRunner.assertEquals(
                "frase clásica",
                true,
                isPalindrome("A man, a plan, a canal: Panama"));

        TestRunner.assertEquals(
                "no es palíndromo",
                false,
                isPalindrome("race a car"));

        TestRunner.assertEquals(
                "solo espacios",
                true,
                isPalindrome(" "));

        TestRunner.assertEquals(
                "cero y letra P",
                false,
                isPalindrome("0P"));

        TestRunner.assertEquals(
                "con signos de puntuación",
                true,
                isPalindrome("No 'x' in Nixon"));

        TestRunner.assertEquals(
                "cadena vacía",
                true,
                isPalindrome(""));

        TestRunner.report();
    }
}
