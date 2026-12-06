package entrevista.nivel2;

import entrevista.TestRunner;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * RETO 07 - Group Anagrams (Intermedio)
 *
 * Dado un arreglo de cadenas, agrupa las que sean anagramas entre sí.
 * El orden de los grupos y el orden dentro de cada grupo no importa.
 *
 * Ejemplos:
 *  groupAnagrams(["eat","tea","tan","ate","nat","bat"])
 *      -> [["ate","eat","tea"], ["bat"], ["nat","tan"]]
 *
 *  groupAnagrams([""])   -> [[""]]
 *  groupAnagrams(["a"])  -> [["a"]]
 *
 * Pistas:
 *  - Dos palabras son anagramas si sus letras ordenadas son iguales.
 *  - Usa ese "texto ordenado" como clave de un HashMap.
 *  - También puedes usar un arreglo de frecuencias como clave.
 *
 * Preguntas típicas de entrevista:
 *  - ¿Qué complejidad tiene ordenar cada palabra?
 *  - ¿Puedes construir una clave en O(n) por palabra?
 */
public class Reto07_GroupAnagrams {

    public static List<List<String>> groupAnagrams(String[] strs) {
        // TODO: implementa tu solución aquí.
        return new ArrayList<>();
    }

    private static List<List<String>> normalizar(List<List<String>> grupos) {
        List<List<String>> resultado = new ArrayList<>();
        for (List<String> grupo : grupos) {
            List<String> copia = new ArrayList<>(grupo);
            Collections.sort(copia);
            resultado.add(copia);
        }
        resultado.sort(Comparator.comparing(Object::toString));
        return resultado;
    }

    private static void comprobar(String nombre, String[] entrada, List<List<String>> esperado) {
        TestRunner.assertEquals(
                nombre,
                normalizar(esperado),
                normalizar(groupAnagrams(entrada)));
    }

    public static void main(String[] args) {
        System.out.println("Reto 07 - Group Anagrams");

        comprobar(
                "varios grupos",
                new String[]{"eat", "tea", "tan", "ate", "nat", "bat"},
                Arrays.asList(
                        Arrays.asList("ate", "eat", "tea"),
                        Collections.singletonList("bat"),
                        Arrays.asList("nat", "tan")));

        comprobar(
                "cadena vacía",
                new String[]{""},
                Collections.singletonList(Collections.singletonList("")));

        comprobar(
                "una sola palabra",
                new String[]{"a"},
                Collections.singletonList(Collections.singletonList("a")));

        comprobar(
                "varias cadenas vacías",
                new String[]{"", ""},
                Collections.singletonList(Arrays.asList("", "")));

        TestRunner.report();
    }
}
