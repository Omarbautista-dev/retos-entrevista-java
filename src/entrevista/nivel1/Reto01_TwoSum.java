package entrevista.nivel1;

import entrevista.TestRunner;

/**
 * RETO 01 - Two Sum (Fácil)
 *
 * Dado un arreglo de enteros nums y un entero target, devuelve los índices
 * de dos números que sumen exactamente target.
 *
 * Reglas:
 *  - Cada entrada tiene exactamente una solución.
 *  - No puedes usar el mismo elemento dos veces.
 *  - El orden de los índices en la respuesta no importa.
 *
 * Ejemplos:
 *  twoSum([2, 7, 11, 15], 9)  -> [0, 1]
 *  twoSum([3, 2, 4], 6)       -> [1, 2]
 *  twoSum([3, 3], 6)          -> [0, 1]
 *
 * Pistas:
 *  - La solución ingenua es O(n^2). ¿Puedes hacerla O(n)?
 *  - Un HashMap permite recordar qué número ya viste y en qué índice.
 *
 * Preguntas típicas de entrevista:
 *  - ¿Qué pasa con números negativos?
 *  - ¿Qué pasa si hay duplicados?
 *  - ¿Cómo manejarías más de una solución?
 */
public class Reto01_TwoSum {

    public static int[] twoSum(int[] nums, int target) {
        // TODO: implementa tu solución aquí.
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        System.out.println("Reto 01 - Two Sum");

        TestRunner.assertEquals(
                "caso básico",
                new int[]{0, 1},
                twoSum(new int[]{2, 7, 11, 15}, 9));

        TestRunner.assertEquals(
                "solución al final",
                new int[]{1, 2},
                twoSum(new int[]{3, 2, 4}, 6));

        TestRunner.assertEquals(
                "dos elementos iguales",
                new int[]{0, 1},
                twoSum(new int[]{3, 3}, 6));

        TestRunner.assertEquals(
                "números negativos",
                new int[]{2, 4},
                twoSum(new int[]{-1, -2, -3, -4, -5}, -8));

        TestRunner.assertEquals(
                "target repetido",
                new int[]{1, 3},
                twoSum(new int[]{1, 5, 1, 5}, 10));

        TestRunner.report();
    }
}
