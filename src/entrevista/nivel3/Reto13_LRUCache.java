package entrevista.nivel3;

import entrevista.TestRunner;

/**
 * RETO 13 - LRU Cache (Difícil)
 *
 * Diseña una estructura de caché con política LRU (Least Recently Used).
 * Debe soportar:
 *  - LRUCache(capacity): crea la caché con esa capacidad.
 *  - get(key): devuelve el valor asociado o -1 si no existe.
 *  - put(key, value): inserta o actualiza. Si la capacidad se supera,
 *    elimina el elemento usado menos recientemente.
 *
 * Requisito: get y put deben ser O(1) en promedio.
 *
 * Ejemplo:
 *  LRUCache cache = new LRUCache(2);
 *  cache.put(1, 1);
 *  cache.put(2, 2);
 *  cache.get(1);    // 1
 *  cache.put(3, 3); // expulsa la clave 2
 *  cache.get(2);    // -1
 *
 * Pistas:
 *  - Combina un HashMap con una lista doblemente enlazada.
 *  - El HashMap te da acceso O(1); la lista mantiene el orden de uso.
 *  - En Java, LinkedHashMap con accessOrder = true puede simplificarlo,
 *    pero en la entrevista suelen pedir implementarlo manualmente.
 *
 * Preguntas típicas de entrevista:
 *  - ¿Cómo manejas una actualización de una clave existente?
 *  - ¿Qué pasa con capacity = 0 o 1?
 *  - ¿Cómo lo harías thread-safe?
 */
public class Reto13_LRUCache {

    public static class LRUCache {

        public LRUCache(int capacity) {
            // TODO: inicializa tu estructura.
        }

        public int get(int key) {
            // TODO: implementa get.
            return -1;
        }

        public void put(int key, int value) {
            // TODO: implementa put.
        }
    }

    public static void main(String[] args) {
        System.out.println("Reto 13 - LRU Cache");

        LRUCache cache = new LRUCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        TestRunner.assertEquals("get clave existente", 1, cache.get(1));
        cache.put(3, 3);
        TestRunner.assertEquals("se expulsa la menos usada", -1, cache.get(2));
        cache.put(4, 4);
        TestRunner.assertEquals("se expulsa la siguiente menos usada", -1, cache.get(1));
        TestRunner.assertEquals("la clave 3 sigue viva", 3, cache.get(3));
        TestRunner.assertEquals("la clave 4 sigue viva", 4, cache.get(4));

        LRUCache cache1 = new LRUCache(1);
        cache1.put(2, 10);
        TestRunner.assertEquals("capacidad 1, get", 10, cache1.get(2));
        cache1.put(3, 20);
        TestRunner.assertEquals("capacidad 1, expulsión", -1, cache1.get(2));
        TestRunner.assertEquals("capacidad 1, nuevo valor", 20, cache1.get(3));

        LRUCache actualizacion = new LRUCache(2);
        actualizacion.put(1, 1);
        actualizacion.put(2, 2);
        actualizacion.put(1, 10);
        TestRunner.assertEquals("put actualiza el valor", 10, actualizacion.get(1));
        actualizacion.put(3, 3);
        TestRunner.assertEquals("la clave actualizada no se expulsa", 10, actualizacion.get(1));
        TestRunner.assertEquals("se expulsa la clave 2", -1, actualizacion.get(2));

        TestRunner.report();
    }
}
