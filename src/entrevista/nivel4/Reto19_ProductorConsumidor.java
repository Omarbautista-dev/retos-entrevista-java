package entrevista.nivel4;

import entrevista.TestRunner;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/**
 * RETO 19 - Productor-Consumidor (Experto)
 *
 * Implementa un buffer acotado compartido entre varios hilos productores y
 * consumidores, usando wait/notify, ReentrantLock/Condition o BlockingQueue.
 *
 * Reglas:
 *  - producir(elemento) debe esperar si el buffer está lleno.
 *  - consumir() debe esperar si el buffer está vacío.
 *  - No se deben perder ni duplicar elementos.
 *  - El buffer debe respetar el orden FIFO.
 *
 * Pistas:
 *  - Con wait/notify: usa un único lock (el monitor del objeto) y notifyAll.
 *  - Espera siempre dentro de un bucle while, nunca con un if.
 *  - Si usas BlockingQueue, el ejercicio se vuelve mucho más corto, pero
 *    en la entrevista suelen pedir la versión con wait/notify.
 *
 * Preguntas típicas de entrevista:
 *  - ¿Por qué while y no if al esperar?
 *  - ¿Por qué notifyAll en lugar de notify?
 *  - ¿Cómo evitarías un deadlock?
 *  - ¿Qué diferencia hay entre un buffer acotado y uno ilimitado?
 */
public class Reto19_ProductorConsumidor {

    public static class BufferAcotado<T> {
        private final Queue<T> cola = new LinkedList<>();
        private final int capacidad;

        public BufferAcotado(int capacidad) {
            if (capacidad <= 0) {
                throw new IllegalArgumentException("La capacidad debe ser mayor que 0");
            }
            this.capacidad = capacidad;
        }

        public synchronized void producir(T elemento) throws InterruptedException {
            // TODO: espera mientras la cola esté llena, agrega y notifica.
            throw new UnsupportedOperationException("TODO: implementa producir");
        }

        public synchronized T consumir() throws InterruptedException {
            // TODO: espera mientras la cola esté vacía, extrae y notifica.
            throw new UnsupportedOperationException("TODO: implementa consumir");
        }
    }

    public static void main(String[] args) {
        System.out.println("Reto 19 - Productor-Consumidor");

        try {
            BufferAcotado<Integer> simple = new BufferAcotado<>(2);
            simple.producir(1);
            simple.producir(2);
            TestRunner.assertEquals("FIFO, primer elemento", 1, simple.consumir());
            TestRunner.assertEquals("FIFO, segundo elemento", 2, simple.consumir());
        } catch (Exception e) {
            TestRunner.check("prueba FIFO (excepción: " + e + ")", false);
        }

        int productores = 3;
        int consumidores = 3;
        int porHilo = 100;
        int total = productores * porHilo;

        BufferAcotado<Integer> buffer = new BufferAcotado<>(10);
        Set<Integer> consumidos = ConcurrentHashMap.newKeySet();
        ExecutorService pool = Executors.newFixedThreadPool(productores + consumidores);
        List<Future<?>> tareas = new ArrayList<>();

        for (int p = 0; p < productores; p++) {
            final int base = p * porHilo;
            tareas.add(pool.submit(() -> {
                for (int i = 0; i < porHilo; i++) {
                    buffer.producir(base + i);
                }
                return null;
            }));
        }

        for (int c = 0; c < consumidores; c++) {
            tareas.add(pool.submit(() -> {
                for (int i = 0; i < porHilo; i++) {
                    consumidos.add(buffer.consumir());
                }
                return null;
            }));
        }

        boolean completado = true;
        try {
            for (Future<?> tarea : tareas) {
                tarea.get(5, TimeUnit.SECONDS);
            }
        } catch (Exception e) {
            completado = false;
            System.out.println("  Excepción o timeout en concurrencia: " + e);
        } finally {
            pool.shutdownNow();
        }

        TestRunner.check("los hilos terminan sin errores ni bloqueos", completado);
        TestRunner.assertEquals(
                "se consumen los " + total + " elementos sin pérdidas ni duplicados",
                total,
                consumidos.size());

        TestRunner.report();
    }
}
