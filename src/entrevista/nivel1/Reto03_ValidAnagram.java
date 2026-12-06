package entrevista.nivel1;

import entrevista.TestRunner;

/**
 * RETO 03 - Valid Anagram (Fácil)
 *
 * Dadas dos cadenas s y t, determina si t es un anagrama de s.
 * Un anagrama usa exactamente las mismas letras, con la misma frecuencia.
 *
 * Puedes asumir que las cadenas contienen solo letras minúsculas en inglés.
 *
 * Ejemplos:
 *  isAnagram("anagram", "nagaram") -> true
 *  isAnagram("rat", "car")         -> false
 *  isAnagram("", "")               -> true
 *
 * Pistas:
 *  - Si las longitudes son distintas, ya puedes responder false.
 *  - Puedes contar frecuencias con un arreglo de 26 posiciones o con un HashMap.
 *  - Otra opción es ordenar ambas cadenas, pero cuesta O(n log n).
 *
 * Preguntas típicas de entrevista:
 *  - ¿Qué cambia si las cadenas pueden tener Unicode?
 *  - ¿Cuál es la complejidad temporal y espacial de tu solución?
 */
public class Reto03_ValidAnagram {

    public static boolean isAnagram(String s, String t) {
        // TODO: implementa tu solución aquí.
        return false;
    }

    public static void main(String[] args) {
        System.out.println("Reto 03 - Valid Anagram");

        TestRunner.assertEquals(
                "anagrama válido",
                true,
                isAnagram("anagram", "nagaram"));

        TestRunner.assertEquals(
                "no es anagrama",
                false,
                isAnagram("rat", "car"));

        TestRunner.assertEquals(
                "ambas vacías",
                true,
                isAnagram("", ""));

        TestRunner.assertEquals(
                "longitudes distintas",
                false,
                isAnagram("a", "ab"));

        TestRunner.assertEquals(
                "mismas letras, distintas frecuencias",
                false,
                isAnagram("aacc", "ccac"));

        TestRunner.report();
    }
}
