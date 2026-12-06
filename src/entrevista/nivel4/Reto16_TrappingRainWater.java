package entrevista.nivel4;

import entrevista.TestRunner;

/**
 * RETO 16 - Trapping Rain Water (Experto)
 *
 * Dado un arreglo height que representa la altura de barras en un mapa de
 * elevación, calcula cuánta agua de lluvia puede retenerse entre las barras.
 *
 * Ejemplo:
 *  height = [0,1,0,2,1,0,1,3,2,1,2,1] -> 6
 *  height = [4,2,0,3,2,5]              -> 9
 *
 * Pistas:
 *  - Para cada posición, el agua atrapada depende del máximo a su izquierda
 *    y del máximo a su derecha: min(maxIzq, maxDer) - height[i].
 *  - La versión con arreglos auxiliares es O(n) tiempo y O(n) espacio.
 *  - La versión óptima usa dos punteros y O(1) espacio adicional.
 *
 * Preguntas típicas de entrevista:
 *  - ¿Puedes resolverlo sin memoria adicional?
 *  - ¿Cómo manejarías alturas negativas o un arreglo vacío?
 *  - ¿Qué pasa si las barras tienen ancho mayor que 1?
 */
public class Reto16_TrappingRainWater {

    public static int trap(int[] height) {
        // TODO: implementa tu solución aquí.
        return 0;
    }

    public static void main(String[] args) {
        System.out.println("Reto 16 - Trapping Rain Water");

        TestRunner.assertEquals(
                "caso clásico",
                6,
                trap(new int[]{0, 1, 0, 2, 1, 0, 1, 3, 2, 1, 2, 1}));

        TestRunner.assertEquals(
                "segundo caso clásico",
                9,
                trap(new int[]{4, 2, 0, 3, 2, 5}));

        TestRunner.assertEquals("arreglo vacío", 0, trap(new int[]{}));

        TestRunner.assertEquals(
                "alturas crecientes",
                0,
                trap(new int[]{1, 2, 3, 4}));

        TestRunner.assertEquals(
                "alturas decrecientes",
                0,
                trap(new int[]{4, 3, 2, 1}));

        TestRunner.assertEquals(
                "una sola barra",
                0,
                trap(new int[]{5}));

        TestRunner.report();
    }
}
