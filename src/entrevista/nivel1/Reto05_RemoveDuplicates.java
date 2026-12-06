package entrevista.nivel1;

import entrevista.TestRunner;

import java.util.Arrays;

/**
 * RETO 05 - Remove Duplicates from Sorted Array (Fácil)
 *
 * Dado un arreglo ordenado nums, elimina los duplicados en el mismo arreglo
 * de forma que cada elemento aparezca una sola vez. Devuelve la cantidad k
 * de elementos únicos.
 *
 * Los primeros k elementos de nums deben contener los valores únicos en el
 * mismo orden. Lo que esté después de la posición k no importa.
 *
 * Ejemplos:
 *  nums = [1, 1, 2]              -> k = 2, nums empieza con [1, 2]
 *  nums = [0,0,1,1,1,2,2,3,3,4]  -> k = 5, nums empieza con [0,1,2,3,4]
 *
 * Pistas:
 *  - Usa dos punteros: uno para recorrer y otro para escribir el siguiente único.
 *  - El arreglo ya está ordenado, así que los duplicados son contiguos.
 *  - No necesitas borrar ni redimensionar el arreglo.
 *
 * Preguntas típicas de entrevista:
 *  - ¿Por qué el problema pide modificar el arreglo en lugar de devolver uno nuevo?
 *  - ¿Qué pasa si el arreglo está vacío?
 */
public class Reto05_RemoveDuplicates {

    public static int removeDuplicates(int[] nums) {
        // TODO: implementa tu solución aquí.
        return 0;
    }

    private static void comprobar(String nombre, int[] entrada, int kEsperada, int[] prefijoEsperado) {
        int k = removeDuplicates(entrada);
        TestRunner.assertEquals(nombre + " (k)", kEsperada, k);
        int limite = Math.max(0, Math.min(k, entrada.length));
        TestRunner.assertEquals(
                nombre + " (primeros k elementos)",
                prefijoEsperado,
                Arrays.copyOf(entrada, limite));
    }

    public static void main(String[] args) {
        System.out.println("Reto 05 - Remove Duplicates from Sorted Array");

        comprobar("caso básico", new int[]{1, 1, 2}, 2, new int[]{1, 2});
        comprobar("varios duplicados",
                new int[]{0, 0, 1, 1, 1, 2, 2, 3, 3, 4},
                5,
                new int[]{0, 1, 2, 3, 4});
        comprobar("arreglo vacío", new int[]{}, 0, new int[]{});
        comprobar("un elemento", new int[]{1}, 1, new int[]{1});
        comprobar("todos iguales", new int[]{1, 1, 1}, 1, new int[]{1});
        comprobar("sin duplicados", new int[]{-2, -1, 0, 1}, 4, new int[]{-2, -1, 0, 1});

        TestRunner.report();
    }
}
