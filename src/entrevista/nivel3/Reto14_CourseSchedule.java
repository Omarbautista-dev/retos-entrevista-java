package entrevista.nivel3;

import entrevista.TestRunner;

/**
 * RETO 14 - Course Schedule (Difícil)
 *
 * Hay numCourses cursos numerados de 0 a numCourses - 1. Cada par
 * prerequisites[i] = [a, b] significa que debes tomar el curso b antes que el a.
 *
 * Determina si es posible terminar todos los cursos.
 *
 * Ejemplos:
 *  canFinish(2, [[1, 0]])              -> true
 *  canFinish(2, [[1, 0], [0, 1]])      -> false  (ciclo)
 *  canFinish(1, [])                    -> true
 *
 * Pistas:
 *  - Es un problema de detección de ciclos en un grafo dirigido.
 *  - Puedes usar DFS con tres estados: no visitado, visitando, visitado.
 *  - O usar Kahn (BFS topológico): cuenta los grados de entrada.
 *  - Si al final no procesaste todos los cursos, hay un ciclo.
 *
 * Preguntas típicas de entrevista:
 *  - ¿Cuál es la complejidad con lista de adyacencia?
 *  - ¿Cómo devolverías un orden válido de cursos?
 */
public class Reto14_CourseSchedule {

    public static boolean canFinish(int numCourses, int[][] prerequisites) {
        // TODO: implementa tu solución aquí.
        return false;
    }

    public static void main(String[] args) {
        System.out.println("Reto 14 - Course Schedule");

        TestRunner.assertEquals(
                "un prerrequisito",
                true,
                canFinish(2, new int[][]{{1, 0}}));

        TestRunner.assertEquals(
                "ciclo de dos cursos",
                false,
                canFinish(2, new int[][]{{1, 0}, {0, 1}}));

        TestRunner.assertEquals(
                "sin prerrequisitos",
                true,
                canFinish(1, new int[][]{}));

        TestRunner.assertEquals(
                "cadena de prerrequisitos",
                true,
                canFinish(4, new int[][]{{1, 0}, {2, 1}, {3, 2}}));

        TestRunner.assertEquals(
                "ciclo de tres cursos",
                false,
                canFinish(3, new int[][]{{0, 1}, {1, 2}, {2, 0}}));

        TestRunner.report();
    }
}
