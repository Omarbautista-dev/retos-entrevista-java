package entrevista.nivel2;

import entrevista.TestRunner;

/**
 * RETO 06 - Maximum Subarray (Intermedio)
 *
 * Dado un arreglo de enteros nums, encuentra el subarreglo contiguo (con al
 * menos un elemento) que tenga la suma más grande y devuelve esa suma.
 *
 * Ejemplos:
 *  maxSubArray([-2,1,-3,4,-1,2,1,-5,4]) -> 6   (subarreglo [4,-1,2,1])
 *  maxSubArray([1])                     -> 1
 *  maxSubArray([5,4,-1,7,8])            -> 23
 *  maxSubArray([-3,-1,-2])              -> -1
 *
 * Pistas:
 *  - Algoritmo de Kadane: en cada posición decide si continuar el subarreglo
 *    actual o empezar uno nuevo desde el elemento actual.
 *  - Mantén la mejor suma vista hasta ahora.
 *  - La solución debe ser O(n).
 *
 * Preguntas típicas de entrevista:
 *  - ¿Cómo encontrarías también los índices del subarreglo?
 *  - ¿Qué pasa si el arreglo puede estar vacío? Aquí asumimos que no.
 */
public class Reto06_MaximumSubarray {

    public static int maxSubArray(int[] nums) {
        // TODO: implementa tu solución aquí.
        return 0;
    }

    public static void main(String[] args) {
        System.out.println("Reto 06 - Maximum Subarray");

        TestRunner.assertEquals(
                "caso clásico",
                6,
                maxSubArray(new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4}));

        TestRunner.assertEquals(
                "un elemento",
                1,
                maxSubArray(new int[]{1}));

        TestRunner.assertEquals(
                "casi todo positivo",
                23,
                maxSubArray(new int[]{5, 4, -1, 7, 8}));

        TestRunner.assertEquals(
                "todos negativos",
                -1,
                maxSubArray(new int[]{-3, -1, -2}));

        TestRunner.assertEquals(
                "un negativo",
                -1,
                maxSubArray(new int[]{-1}));

        TestRunner.report();
    }
}
