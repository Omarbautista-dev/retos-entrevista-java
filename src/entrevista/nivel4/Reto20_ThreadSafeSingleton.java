package entrevista.nivel4;

import entrevista.TestRunner;

import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

/**
 * RETO 20 - Thread-safe Singleton (Experto)
 *
 * Implementa una clase Configuracion con inicialización perezosa (lazy) y
 * thread-safe. Muchos hilos pueden llamar a getInstance() al mismo tiempo y
 * todos deben recibir exactamente la misma instancia.
 *
 * Requisitos:
 *  - El constructor debe ser privado.
 *  - La instancia se crea solo cuando se usa por primera vez.
 *  - No se deben crear dos instancias bajo concurrencia.
 *
 * Pistas:
 *  - Opción 1: getInstance() synchronized (simple, pero serializa todas las llamadas).
 *  - Opción 2: double-checked locking con volatile.
 *  - Opción 3: holder idiom con una clase estática interna.
 *  - Opción 4: enum singleton (la más robusta frente a reflexión y serialización).
 *
 * Preguntas típicas de entrevista:
 *  - ¿Por qué volatile es necesario en double-checked locking?
 *  - ¿Cómo rompe la reflexión el patrón singleton?
 *  - ¿Qué problema hay con la serialización de un singleton?
 *  - ¿Es realmente necesario un singleton en este caso?
 */
public class Reto20_ThreadSafeSingleton {

    public static class Configuracion {

        private Configuracion() {
            // Constructor privado: nadie fuera de la clase puede crear instancias.
        }

        public static Configuracion getInstance() {
            // TODO: implementa la inicialización perezosa y thread-safe.
            return null;
        }

        public String nombre() {
            return "configuracion-global";
        }
    }

    public static void main(String[] args) throws Exception {
        System.out.println("Reto 20 - Thread-safe Singleton");

        int hilos = 50;
        ExecutorService pool = Executors.newFixedThreadPool(10);
        CountDownLatch inicio = new CountDownLatch(1);
        Set<Configuracion> instancias = ConcurrentHashMap.newKeySet();
        List<Future<?>> tareas = new ArrayList<>();

        for (int i = 0; i < hilos; i++) {
            tareas.add(pool.submit(() -> {
                inicio.await();
                Configuracion instancia = Configuracion.getInstance();
                if (instancia != null) {
                    instancias.add(instancia);
                }
                return null;
            }));
        }

        inicio.countDown();
        boolean completado = true;
        try {
            for (Future<?> tarea : tareas) {
                tarea.get(5, TimeUnit.SECONDS);
            }
        } catch (Exception e) {
            completado = false;
            System.out.println("  Excepción o timeout: " + e);
        } finally {
            pool.shutdownNow();
        }

        Configuracion una = Configuracion.getInstance();

        TestRunner.check("los hilos terminan sin errores", completado);
        TestRunner.assertNotNull("getInstance devuelve una instancia", una);
        TestRunner.assertEquals("todos los hilos reciben la misma instancia", 1, instancias.size());

        boolean constructorPrivado = false;
        try {
            constructorPrivado = Modifier.isPrivate(
                    Configuracion.class.getDeclaredConstructor().getModifiers());
        } catch (Exception ignored) {
            // Si no se puede inspeccionar, el check queda en false.
        }
        TestRunner.check("el constructor es privado", constructorPrivado);

        TestRunner.report();
    }
}
