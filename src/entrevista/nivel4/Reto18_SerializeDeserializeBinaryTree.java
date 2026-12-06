package entrevista.nivel4;

import entrevista.TestRunner;

import java.util.LinkedList;
import java.util.Queue;

/**
 * RETO 18 - Serialize and Deserialize Binary Tree (Experto)
 *
 * Diseña dos métodos:
 *  - serialize(root): convierte un árbol binario en una cadena.
 *  - deserialize(data): reconstruye el árbol a partir de esa cadena.
 *
 * El formato de la cadena es libre, pero deserialize(serialize(root)) debe
 * devolver un árbol estructuralmente idéntico al original.
 *
 * Ejemplo:
 *         1
 *        / \
 *       2   3
 *          / \
 *         4   5
 *
 *  roundtrip(árbol) -> árbol equivalente
 *
 * Pistas:
 *  - Un recorrido preorden con marcadores para los null funciona bien.
 *  - También puedes usar BFS por niveles.
 *  - Separa los valores con un delimitador que no aparezca en los datos.
 *  - Cuidado con valores negativos y árboles degenerados.
 *
 * Preguntas típicas de entrevista:
 *  - ¿Cómo distingues un nodo nulo de un valor real?
 *  - ¿Qué pasa con árboles muy grandes o muy profundos?
 *  - ¿Cómo harías el formato compatible entre versiones?
 */
public class Reto18_SerializeDeserializeBinaryTree {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    public static String serialize(TreeNode root) {
        // TODO: implementa tu solución aquí.
        return "";
    }

    public static TreeNode deserialize(String data) {
        // TODO: implementa tu solución aquí.
        return null;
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

    private static boolean sameTree(TreeNode a, TreeNode b) {
        if (a == null && b == null) {
            return true;
        }
        if (a == null || b == null || a.val != b.val) {
            return false;
        }
        return sameTree(a.left, b.left) && sameTree(a.right, b.right);
    }

    private static void comprobar(String nombre, TreeNode original) {
        String data = serialize(original);
        TestRunner.assertNotNull(nombre + " (serialize no debe ser null)", data);
        TreeNode reconstruido = deserialize(data);
        TestRunner.check(nombre + " (roundtrip)", sameTree(original, reconstruido));
    }

    public static void main(String[] args) {
        System.out.println("Reto 18 - Serialize and Deserialize Binary Tree");

        comprobar("árbol del ejemplo", build(new Integer[]{1, 2, 3, null, null, 4, 5}));
        comprobar("árbol vacío", build(new Integer[]{}));
        comprobar("un solo nodo", build(new Integer[]{1}));
        comprobar("árbol degenerado a la izquierda", build(new Integer[]{5, 4, null, 3, null, 2, null, 1}));
        comprobar("valores negativos", build(new Integer[]{-1, -2, -3, null, null, -4, -5}));

        TestRunner.report();
    }
}
