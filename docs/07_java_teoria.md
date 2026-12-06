# Teoría Java para entrevistas

Preguntas conceptuales que suelen aparecer junto a los ejercicios de código.
Las respuestas son breves: en una entrevista debes poder ampliarlas con un
ejemplo.

## 1. Programación orientada a objetos

**¿Cuáles son los cuatro pilares?**

- **Encapsulación:** ocultar el estado interno y exponer una interfaz controlada.
- **Herencia:** reutilizar comportamiento a partir de una clase base.
- **Polimorfismo:** un mismo método puede comportarse distinto según el tipo real.
- **Abstracción:** modelar lo esencial y ocultar los detalles.

**¿Interfaz o clase abstracta?**

- Interfaz: contrato, permite múltiples implementaciones y herencia múltiple de
  tipos. Úsala cuando defines capacidades.
- Clase abstracta: puede tener estado, constructores y métodos concretos. Úsala
  cuando hay una base común parcial.

**¿Sobrecarga y sobrescritura?**

- Sobrecarga (*overloading*): mismo nombre, distintos parámetros, se resuelve en
  compilación.
- Sobrescritura (*overriding*): misma firma en una subclase, se resuelve en
  ejecución.

**¿Qué significa `final`?**

- En una variable: no se puede reasignar la referencia.
- En un método: no se puede sobrescribir.
- En una clase: no se puede heredar.

**¿Qué es inmutabilidad?**

Un objeto inmutable no cambia después de construirse. Facilita la concurrencia,
la caché y la seguridad. En Java: campos `private final`, sin setters, copias
defensivas de colecciones mutables.

---

## 2. `equals`, `hashCode` y `toString`

**Contrato de `equals`**

- Reflexivo: `x.equals(x)` es `true`.
- Simétrico: `x.equals(y)` implica `y.equals(x)`.
- Transitivo.
- Consistente mientras el objeto no cambie.
- `x.equals(null)` debe ser `false`.

**Contrato de `hashCode`**

- Si `x.equals(y)`, entonces `x.hashCode() == y.hashCode()`.
- Si dos objetos tienen el mismo hash, no tienen por qué ser iguales.
- Si cambias `equals`, debes cambiar `hashCode`.

**¿Por qué importa?**

`HashMap` y `HashSet` usan el hash para localizar la cubeta y luego `equals`
para confirmar. Si el contrato se rompe, puedes no encontrar objetos que sí
están en la colección.

**`==` frente a `equals`**

- `==` compara referencias (o valores primitivos).
- `equals` compara contenido según la implementación.

**Buenas prácticas**

- Usa `Objects.equals` y `Objects.hash`.
- Implementa `toString` para depuración.
- En clases mutables, evita usarlas como claves de `HashMap`.

---

## 3. Strings

**¿Por qué `String` es inmutable?**

- Seguridad: no cambia al pasarla entre componentes.
- Caché del pool de strings.
- Uso seguro como clave de `HashMap`.
- Thread-safe por naturaleza.

**¿Qué es el string pool?**

Un área donde Java reutiliza literales. `"hola" == "hola"` suele ser `true`
porque apuntan al mismo literal. `new String("hola")` crea un objeto nuevo, así
que `==` sería `false`; usa `equals`.

**`String`, `StringBuilder` y `StringBuffer`**

- `String`: inmutable, adecuado para valores constantes.
- `StringBuilder`: mutable, no thread-safe, ideal para concatenar en un bucle.
- `StringBuffer`: mutable y sincronizado; normalmente `StringBuilder` es mejor
  salvo que necesites seguridad entre hilos.

**¿Por qué no concatenar en un bucle con `+`?**

Cada concatenación puede crear un objeto nuevo, dando O(n²) en bucles grandes.
Usa `StringBuilder`.

---

## 4. Colecciones

**`ArrayList` frente a `LinkedList`**

- `ArrayList`: arreglo redimensionable, acceso O(1), inserción al final O(1)
  amortizado, inserción al inicio O(n).
- `LinkedList`: lista doblemente enlazada, acceso O(n), inserción/eliminación
  O(1) si ya tienes el nodo. En la práctica suele rendir peor por caché.

**`HashMap` por dentro**

- Arreglo de cubetas.
- Calcula el hash de la clave y el índice.
- Si hay colisión, recorre la cubeta.
- Java 8+ convierte una cubeta muy colisionada en árbol rojo-negro.
- Redimensiona cuando supera el factor de carga (0.75 por defecto).

**`HashSet` frente a `TreeSet`**

- `HashSet`: O(1) promedio, sin orden.
- `TreeSet`: O(log n), ordenado.

**`LinkedHashMap`**

Mantiene orden de inserción o de acceso. Con `accessOrder = true` sirve para
implementar un LRU de forma sencilla.

**`ArrayDeque`**

Es la opción recomendada para pila y cola. Es más eficiente que `Stack` y que
`LinkedList` en la mayoría de casos.

**`PriorityQueue`**

Heap binario. La cima es el mínimo por defecto; usa un comparador para invertir.

**¿Qué es un iterador fail-fast?**

Un iterador de `ArrayList` o `HashMap` lanza `ConcurrentModificationException`
si la colección se modifica estructuralmente durante la iteración, salvo que uses
el propio `iterator.remove()` o una colección concurrente.

---

## 5. Genéricos

**¿Qué es el type erasure?**

El compilador borra la información de tipos genéricos en tiempo de ejecución.
Por eso no puedes hacer `new T()` ni `instanceof List<String>` directamente.

**¿Para qué sirven los comodines?**

- `? extends T`: puedes leer como `T` (productor).
- `? super T`: puedes escribir `T` (consumidor).
- Regla: *PECS* — Producer Extends, Consumer Super.

**¿Por qué no se pueden crear arreglos genéricos?**

Por la erosión de tipos y la seguridad de tipos en tiempo de ejecución. Se usan
colecciones o `Array.newInstance` con reflexión.

---

## 6. Excepciones

**Checked frente a unchecked**

- Checked: el compilador obliga a capturarlas o declararlas (`IOException`).
- Unchecked: errores de programación (`NullPointerException`,
  `IllegalArgumentException`), subclases de `RuntimeException`.

**`throw` frente a `throws`**

- `throw` lanza una excepción.
- `throws` declara que un método puede lanzarla.

**`try-with-resources`**

Cierra automáticamente recursos que implementan `AutoCloseable`, incluso si hay
excepción. Evita fugas y código repetido en `finally`.

**`finally`**

Se ejecuta normalmente al salir del `try`, haya o no excepción. Cuidado si
contiene `return`, porque puede ocultar excepciones.

**`final`, `finally`, `finalize`**

- `final`: modificador de no reasignación/herencia.
- `finally`: bloque de limpieza.
- `finalize`: método obsoleto del recolector; no lo uses.

---

## 7. Streams y lambdas

**¿Qué es un stream?**

Una abstracción para procesar secuencias de datos de forma declarativa. No
almacena datos; se consume una sola vez.

**Operaciones intermedias y terminales**

- Intermedias: `map`, `filter`, `sorted`, `distinct`, `limit` (lazy).
- Terminales: `collect`, `forEach`, `reduce`, `count`, `anyMatch`.

**¿Cuándo usar streams?**

Cuando mejora la claridad. En bucles muy calientes o con lógica compleja, un
bucle tradicional puede ser más legible y rápido.

**¿Qué es una lambda?**

Una implementación concisa de una interfaz funcional (un solo método abstracto).

**¿Qué es `Optional`?**

Un contenedor que representa un valor que puede estar ausente. Úsalo para
retornos, no como campo ni parámetro indiscriminadamente.

---

## 8. Concurrencia

**¿Cómo crear un hilo?**

- Extender `Thread` y sobrescribir `run`.
- Implementar `Runnable` y pasarlo a un `Thread`.
- Usar `ExecutorService` (preferido en aplicaciones reales).

**`start()` frente a `run()`**

`start()` crea un nuevo hilo y ejecuta `run()` en él. Llamar a `run()`
directamente ejecuta el código en el hilo actual.

**`synchronized`**

Garantiza exclusión mutua y visibilidad. Puede aplicarse a métodos o bloques.
El monitor se libera al salir del bloque, incluso por excepción.

**`volatile`**

Garantiza visibilidad y orden, pero no atomicidad. No sirve para `i++`.

**`wait`, `notify`, `notifyAll`**

Deben llamarse dentro de un bloque `synchronized` sobre el mismo monitor.
`wait` libera el monitor; `sleep` no. Usa `while` para comprobar la condición.

**`sleep` frente a `wait`**

- `sleep`: pausa el hilo, no libera locks.
- `wait`: espera una condición, libera el monitor.

**`Callable` frente a `Runnable`**

`Callable` devuelve un valor y puede lanzar excepciones comprobadas. `Runnable`
no devuelve nada.

**`Future` y `CompletableFuture`**

`Future` representa un resultado asíncrono; `CompletableFuture` permite
composición, encadenamiento y callbacks.

**Clases concurrentes útiles**

- `ConcurrentHashMap`
- `CopyOnWriteArrayList`
- `BlockingQueue`
- `AtomicInteger`, `AtomicLong`, `LongAdder`
- `ReentrantLock`, `ReadWriteLock`
- `CountDownLatch`, `CyclicBarrier`, `Semaphore`

**¿Qué es un deadlock?**

Dos o más hilos se bloquean esperando recursos que el otro retiene. Prevención:
adquirir locks en un orden global, usar timeouts, reducir secciones críticas.

**¿Qué es `ThreadLocal`?**

Una variable cuyo valor es independiente por hilo. Útil para contextos, pero
puede provocar fugas si no se limpia en pools de hilos.

---

## 9. JVM y memoria

**¿Qué áreas de memoria existen?**

- **Heap:** objetos y arreglos; gestionado por el GC.
- **Stack:** marcos de llamada y variables locales por hilo.
- **Metaspace:** metadatos de clases (desde Java 8).
- **Program Counter y native stack:** estado de ejecución.

**¿Cómo funciona el recolector de basura?**

Recolecta objetos que ya no son alcanzables. La mayoría de GC modernos son
generacionales: separan objetos jóvenes y viejos. No debes llamar a
`System.gc()` en producción.

**¿Qué es el class loading?**

El proceso de cargar, enlazar e inicializar clases. Los class loaders permiten
aislamiento y carga dinámica.

**¿Qué es JIT?**

Compilación justo a tiempo: la JVM compila código caliente a código máquina para
mejorar el rendimiento.

---

## 10. Java moderno

**`var`**

Inferencia de tipo local. No es tipado dinámico; el tipo se fija en compilación.

**Records**

Clases de datos concisas e inmutables por defecto. Generan constructor,
`equals`, `hashCode` y `toString`.

**Sealed classes**

Restringen qué clases pueden heredar de una jerarquía. Útiles con pattern
matching.

**Pattern matching**

Permite comprobar tipo y extraer componentes de forma concisa en `instanceof` y
`switch`.

**Text blocks**

Cadenas multilínea con `"""`. Útiles para JSON, SQL o HTML en pruebas.

**Switch expressions**

Devuelven un valor y evitan el fall-through accidental.

**`Optional`**

Representa ausencia de valor. No lo uses para reemplazar todos los `null` ni
como clave de colecciones.

---

## Preguntas rápidas de repaso

1. ¿Por qué `String` es inmutable?
2. ¿Qué relación hay entre `equals` y `hashCode`?
3. ¿Cuándo usarías `ArrayList` y cuándo `LinkedList`?
4. ¿Qué diferencia hay entre una interfaz y una clase abstracta?
5. ¿Qué hace `volatile` y qué no hace?
6. ¿Por qué `wait` debe ir dentro de un `while`?
7. ¿Qué es el type erasure?
8. ¿Qué diferencia hay entre excepción checked y unchecked?
9. ¿Qué es un stream y por qué solo se consume una vez?
10. ¿Cómo evitarías un deadlock?
11. ¿Qué estructuras usarías para un LRU?
12. ¿Cómo detectarías un ciclo en un grafo dirigido?
13. ¿Qué es la complejidad de `HashMap.get` en promedio y en el peor caso?
14. ¿Cuándo un `PriorityQueue` es mejor que ordenar todo?
15. ¿Qué riesgos tiene un singleton?
