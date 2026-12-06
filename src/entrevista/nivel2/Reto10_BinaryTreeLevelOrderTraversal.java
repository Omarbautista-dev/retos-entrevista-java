package entrevista.nivel2;

import entrevista.TestRunner;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

/**
 * RETO 10 - Binary Tree Level Order Traversal (Intermedio)
 *
 * Dada la raíz de un árbol binario, devuelve los valores de sus nodos por
 * niveles, de izquierda a derecha.
 *
 * Ejemplo:
 *         3
 *        / \
 *       9  20
 *          / \
 *         15  7
 *
 *  levelOrder(raíz) -> [[3], [9, 20], [15, 7]]
 *
 * Pistas:
 *  - Recorrido BFS con una cola.
 *  - En cada iteración procesa exactamente los nodos del nivel actual.
 *  - Guarda el tamaño de la cola antes de empezar el nivel.
 *
 * Preguntas típicas de entrevista:
 *  - ¿Cómo lo harías con DFS?
 *  - ¿Qué diferencia hay entre BFS y DFS en memoria?
 */
public class Reto10_BinaryTreeLevelOrderTraversal {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static List<List<Integer>> levelOrder(TreeNode root) {
        // TODO: implementa tu solución aquí.
        return new ArrayList<>();
    }

    private static TreeNode build(Integer[] values) {
        if (values == null || values.length == 0 || values[0] == null) {
            return null;
        }
        TreeNode root = new TreeNode(values[0]);
        Queue<TreeNode> cola = new LinkedList<>();
        cola.add(root);
        int i = 1;
        while (!cola.isEmpty() && i < values.length) {
            TreeNode actual = cola.poll();
            if (i < values.length && values[i] != null) {
                actual.left = new TreeNode(values[i]);
                cola.add(actual.left);
            }
            i++;
            if (i < values.length && values[i] != null) {
                actual.right = new TreeNode(values[i]);
                cola.add(actual.right);
            }
            i++;
        }
        return root;
    }

    public static void main(String[] args) {
        System.out.println("Reto 10 - Binary Tree Level Order Traversal");

        TestRunner.assertEquals(
                "árbol del ejemplo",
                Arrays.asList(
                        Arrays.asList(3),
                        Arrays.asList(9, 20),
                        Arrays.asList(15, 7)),
                levelOrder(build(new Integer[]{3, 9, 20, null, null, 15, 7})));

        TestRunner.assertEquals(
                "árbol vacío",
                new ArrayList<List<Integer>>(),
                levelOrder(build(new Integer[]{})));

        TestRunner.assertEquals(
                "un solo nodo",
                Arrays.asList(Arrays.asList(1)),
                levelOrder(build(new Integer[]{1})));

        TestRunner.assertEquals(
                "árbol incompleto",
                Arrays.asList(
                        Arrays.asList(1),
                        Arrays.asList(2, 3),
                        Arrays.asList(4, 5)),
                levelOrder(build(new Integer[]{1, 2, 3, 4, null, null, 5})));

        TestRunner.report();
    }
}
