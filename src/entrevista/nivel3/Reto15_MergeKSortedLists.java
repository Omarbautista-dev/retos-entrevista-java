package entrevista.nivel3;

import entrevista.TestRunner;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * RETO 15 - Merge k Sorted Lists (Difícil)
 *
 * Dadas k listas enlazadas ordenadas, combínalas en una sola lista ordenada
 * y devuelve su cabeza.
 *
 * Ejemplo:
 *  listas = [1->4->5, 1->3->4, 2->6]
 *  resultado = 1->1->2->3->4->4->5->6
 *
 * Pistas:
 *  - Una opción simple es comparar las k cabezas en cada paso: O(N*k).
 *  - Una cola de prioridad (PriorityQueue) mejora a O(N log k).
 *  - También puedes usar divide y vencerás, fusionando pares de listas.
 *
 * Preguntas típicas de entrevista:
 *  - ¿Por qué una PriorityQueue es mejor que ordenar todos los valores?
 *  - ¿Qué pasa si k = 0 o si todas las listas están vacías?
 *  - ¿Cómo lo harías si las listas fueran demasiado grandes para caber en memoria?
 */
public class Reto15_MergeKSortedLists {

    public static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }

    public static ListNode mergeKLists(ListNode[] lists) {
        // TODO: implementa tu solución aquí.
        return null;
    }

    private static ListNode build(int... values) {
        ListNode dummy = new ListNode(0);
        ListNode actual = dummy;
        for (int value : values) {
            actual.next = new ListNode(value);
            actual = actual.next;
        }
        return dummy.next;
    }

    private static List<Integer> toList(ListNode head) {
        List<Integer> resultado = new ArrayList<>();
        ListNode actual = head;
        while (actual != null) {
            resultado.add(actual.val);
            actual = actual.next;
        }
        return resultado;
    }

    public static void main(String[] args) {
        System.out.println("Reto 15 - Merge k Sorted Lists");

        TestRunner.assertEquals(
                "tres listas",
                Arrays.asList(1, 1, 2, 3, 4, 4, 5, 6),
                toList(mergeKLists(new ListNode[]{
                        build(1, 4, 5),
                        build(1, 3, 4),
                        build(2, 6)})));

        TestRunner.assertEquals(
                "sin listas",
                new ArrayList<Integer>(),
                toList(mergeKLists(new ListNode[]{})));

        TestRunner.assertEquals(
                "una lista vacía",
                new ArrayList<Integer>(),
                toList(mergeKLists(new ListNode[]{null})));

        TestRunner.assertEquals(
                "listas de un elemento",
                Arrays.asList(0, 1, 2),
                toList(mergeKLists(new ListNode[]{
                        build(1),
                        build(0),
                        build(2)})));

        TestRunner.assertEquals(
                "listas con null intercalados",
                Arrays.asList(1, 2, 3),
                toList(mergeKLists(new ListNode[]{
                        build(1, 3),
                        null,
                        build(2)})));

        TestRunner.report();
    }
}
