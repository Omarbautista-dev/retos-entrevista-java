package entrevista.nivel1;

import entrevista.TestRunner;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * RETO 04 - Reverse Linked List (Fácil)
 *
 * Invierte una lista enlazada simple y devuelve la nueva cabeza.
 *
 * Ejemplos:
 *  1 -> 2 -> 3 -> 4 -> 5  se convierte en  5 -> 4 -> 3 -> 2 -> 1
 *  null                   sigue siendo null
 *  1                      sigue siendo 1
 *
 * Pistas:
 *  - Necesitas tres referencias: anterior, actual y siguiente.
 *  - Guarda el siguiente antes de cambiar el enlace.
 *  - También puedes resolverlo con recursión, pero cuidado con listas muy largas.
 *
 * Preguntas típicas de entrevista:
 *  - ¿Puedes hacerlo iterativamente y recursivamente?
 *  - ¿Cuál es la complejidad espacial de cada versión?
 */
public class Reto04_ReverseLinkedList {

    public static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }

    public static ListNode reverseList(ListNode head) {
        // TODO: implementa tu solución aquí.
        return head;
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
        System.out.println("Reto 04 - Reverse Linked List");

        TestRunner.assertEquals(
                "lista de cinco elementos",
                Arrays.asList(5, 4, 3, 2, 1),
                toList(reverseList(build(1, 2, 3, 4, 5))));

        TestRunner.assertEquals(
                "lista vacía",
                new ArrayList<Integer>(),
                toList(reverseList(null)));

        TestRunner.assertEquals(
                "un solo elemento",
                Arrays.asList(7),
                toList(reverseList(build(7))));

        TestRunner.assertEquals(
                "dos elementos",
                Arrays.asList(2, 1),
                toList(reverseList(build(1, 2))));

        TestRunner.report();
    }
}
