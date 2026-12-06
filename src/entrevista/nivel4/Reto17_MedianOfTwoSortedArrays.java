package entrevista.nivel4;

import entrevista.TestRunner;

/**
 * RETO 17 - Median of Two Sorted Arrays (Experto)
 *
 * Dados dos arreglos ordenados nums1 y nums2, devuelve la mediana del
 * conjunto combinado. La complejidad esperada es O(log(min(m, n))).
 *
 * Ejemplos:
 *  findMedianSortedArrays([1, 3], [2])    -> 2.0
 *  findMedianSortedArrays([1, 2], [3, 4]) -> 2.5
 *  findMedianSortedArrays([], [1])        -> 1.0
 *
 * Pistas:
 *  - La solución O(m + n) es sencilla, pero la entrevista suele pedir
 *    la versión logarítmica.
 *  - Piensa en particionar los dos arreglos en izquierda y derecha.
 *  - La partición correcta cumple: maxIzq <= minDer en ambos lados.
 *  - Usa búsqueda binaria sobre el arreglo más pequeño.
 *
 * Preguntas típicas de entrevista:
 *  - ¿Cómo manejas arreglos vacíos?
 *  - ¿Qué pasa con longitudes pares e impares?
 *  - ¿Por qué buscar en el arreglo más pequeño?
 */
public class Reto17_MedianOfTwoSortedArrays {

    public static double findMedianSortedArrays(int[] nums1, int[] nums2) {
        // TODO: implementa tu solución aquí.
        return 0.0;
    }

    public static void main(String[] args) {
        System.out.println("Reto 17 - Median of Two Sorted Arrays");

        TestRunner.assertEquals(
                "longitud impar combinada",
                2.0,
                findMedianSortedArrays(new int[]{1, 3}, new int[]{2}));

        TestRunner.assertEquals(
                "longitud par combinada",
                2.5,
                findMedianSortedArrays(new int[]{1, 2}, new int[]{3, 4}));

        TestRunner.assertEquals(
                "primer arreglo vacío",
                1.0,
                findMedianSortedArrays(new int[]{}, new int[]{1}));

        TestRunner.assertEquals(
                "segundo arreglo vacío",
                2.0,
                findMedianSortedArrays(new int[]{2}, new int[]{}));

        TestRunner.assertEquals(
                "todos ceros",
                0.0,
                findMedianSortedArrays(new int[]{0, 0}, new int[]{0, 0}));

        TestRunner.report();
    }
}
