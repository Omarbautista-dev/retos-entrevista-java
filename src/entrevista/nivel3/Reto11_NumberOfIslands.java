package entrevista.nivel3;

import entrevista.TestRunner;

/**
 * RETO 11 - Number of Islands (Difícil)
 *
 * Dada una cuadrícula binaria grid donde '1' representa tierra y '0' agua,
 * cuenta el número de islas. Una isla está formada por celdas de tierra
 * conectadas horizontal o verticalmente (no en diagonal).
 *
 * Ejemplo:
 *  1 1 1 1 0
 *  1 1 0 1 0
 *  1 1 0 0 0
 *  0 0 0 0 0
 *  -> 1 isla
 *
 * Pistas:
 *  - Recorre la cuadrícula. Cuando encuentres un '1', incrementa el contador
 *    y "hunde" la isla con DFS o BFS.
 *  - Para hundirla, cambia los '1' visitados por '0' (o usa una matriz de visitados).
 *  - Complejidad esperada: O(filas * columnas).
 *
 * Preguntas típicas de entrevista:
 *  - ¿DFS o BFS? ¿Cuándo elegirías cada uno?
 *  - ¿Qué pasa si no puedes modificar la cuadrícula?
 *  - ¿Cómo evitarías un StackOverflow con una isla enorme?
 */
public class Reto11_NumberOfIslands {

    public static int numIslands(char[][] grid) {
        // TODO: implementa tu solución aquí.
        return 0;
    }

    public static void main(String[] args) {
        System.out.println("Reto 11 - Number of Islands");

        TestRunner.assertEquals(
                "una isla grande",
                1,
                numIslands(new char[][]{
                        {'1', '1', '1', '1', '0'},
                        {'1', '1', '0', '1', '0'},
                        {'1', '1', '0', '0', '0'},
                        {'0', '0', '0', '0', '0'}}));

        TestRunner.assertEquals(
                "tres islas",
                3,
                numIslands(new char[][]{
                        {'1', '1', '0', '0', '0'},
                        {'1', '1', '0', '0', '0'},
                        {'0', '0', '1', '0', '0'},
                        {'0', '0', '0', '1', '1'}}));

        TestRunner.assertEquals(
                "cuadrícula vacía",
                0,
                numIslands(new char[][]{}));

        TestRunner.assertEquals(
                "solo agua",
                0,
                numIslands(new char[][]{{'0'}}));

        TestRunner.assertEquals(
                "solo tierra",
                1,
                numIslands(new char[][]{{'1'}}));

        TestRunner.assertEquals(
                "islas en diagonal no se conectan",
                2,
                numIslands(new char[][]{
                        {'1', '0'},
                        {'0', '1'}}));

        TestRunner.report();
    }
}
