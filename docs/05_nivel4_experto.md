# Nivel 4 — Experto

**Objetivo del nivel:** resolver problemas avanzados de optimización, diseño de
formatos, concurrencia y patrones thread-safe. Aquí importa tanto la
corrección como la capacidad de explicar trade-offs.

Al terminar este nivel deberías poder:

- Optimizar de O(n) espacio a O(1) con dos punteros.
- Diseñar una búsqueda binaria sobre una condición no obvia.
- Serializar y reconstruir estructuras sin perder información.
- Implementar productor-consumidor sin condiciones de carrera.
- Explicar las variantes del patrón singleton y sus riesgos.

---

## Reto 16 — Trapping Rain Water

Archivo: [`Reto16_TrappingRainWater.java`](../src/entrevista/nivel4/Reto16_TrappingRainWater.java)

### Objetivo de aprendizaje

Razonar con máximos acumulados y optimizar espacio con dos punteros.

### Preguntas guía

- ¿De qué depende el agua que se acumula en la posición `i`?
- ¿Qué pasa si conozco el máximo a la izquierda y a la derecha?
- ¿Puedo calcular la respuesta sin guardar ambos arreglos de máximos?
- ¿Qué puntero puedo mover con seguridad: el de menor altura?
- ¿Por qué el agua nunca sale por el lado del máximo menor?

### Enfoque conceptual

El agua en una posición es `min(maxIzquierda, maxDerecha) - altura`. Con dos
arreglos de prefijos y sufijos se calcula directamente en O(n) espacio. Con dos
punteros, mantén `maxIzquierda` y `maxDerecha`; mueve el lado con menor altura,
porque ese lado ya está limitado por el máximo contrario.

### Casos límite

- Arreglo vacío.
- Menos de tres barras: no se puede retener agua.
- Alturas estrictamente crecientes o decrecientes.
- Mesetas y ceros.
- Una sola barra.
- Alturas muy grandes: cuidado con desbordamientos si sumas mucho.

### Complejidad objetivo

- Con arreglos auxiliares: O(n) tiempo, O(n) espacio.
- Con dos punteros: O(n) tiempo, O(1) espacio.

### Errores comunes

- Calcular `maxIzquierda - altura` sin considerar el lado derecho.
- Mover el puntero equivocado.
- Sumar agua en los extremos.
- No manejar arreglos de tamaño 0, 1 o 2.
- Confundir el agua retenida con el volumen total de las barras.

---

## Reto 17 — Median of Two Sorted Arrays

Archivo: [`Reto17_MedianOfTwoSortedArrays.java`](../src/entrevista/nivel4/Reto17_MedianOfTwoSortedArrays.java)

### Objetivo de aprendizaje

Diseñar una búsqueda binaria sobre una partición, no sobre un valor.

### Preguntas guía

- Si pudiera combinar ambos arreglos, ¿dónde estaría la mediana?
- ¿Cómo divido los elementos en una mitad izquierda y una derecha?
- ¿Qué condición debe cumplir la partición?
- ¿Por qué conviene aplicar búsqueda binaria sobre el arreglo más pequeño?
- ¿Cómo manejo los bordes de la partición sin acceder fuera del arreglo?
- ¿Qué cambia si el total de elementos es par o impar?

### Enfoque conceptual

Particiona ambos arreglos en dos mitades de tamaño casi igual. La partición es
válida si el mayor de la izquierda es menor o igual que el menor de la derecha
en ambos arreglos. Ajusta la partición con búsqueda binaria sobre el arreglo
más pequeño. Usa centinelas negativos/positivos para los extremos.

### Casos límite

- Uno de los arreglos está vacío.
- Longitudes muy distintas.
- Total de elementos par e impar.
- Valores duplicados.
- Negativos.
- Todos los valores iguales.

### Complejidad objetivo

- Tiempo: O(log(min(m, n))).
- Espacio: O(1).

### Errores comunes

- Acceder a índices fuera del arreglo al particionar.
- Usar división entera sin ajustar correctamente la partición.
- Comparar los valores equivocados en los bordes.
- No manejar arreglos vacíos.
- Olvidar la diferencia entre mediana par e impar.

---

## Reto 18 — Serialize and Deserialize Binary Tree

Archivo: [`Reto18_SerializeDeserializeBinaryTree.java`](../src/entrevista/nivel4/Reto18_SerializeDeserializeBinaryTree.java)

### Objetivo de aprendizaje

Diseñar un formato de datos que preserve estructura y valores.

### Preguntas guía

- ¿Cómo distingo un nodo nulo de un valor real?
- ¿Qué recorrido del árbol conserva suficiente información para reconstruirlo?
- ¿Qué delimitador no puede aparecer en los datos?
- ¿Cómo sé cuándo termina la serialización de un subárbol?
- ¿Qué pasa con valores negativos?
- ¿Cómo afecta la profundidad del árbol a la recursión?

### Enfoque conceptual

Un recorrido preorden con marcadores para `null` permite reconstruir el árbol
con un índice o una cola de tokens. También funciona BFS por niveles. Convierte
los valores a texto y sepáralos con un delimitador claro; los marcadores de
`null` evitan ambigüedad.

### Casos límite

- Árbol vacío.
- Un solo nodo.
- Árbol sesgado a izquierda o derecha.
- Valores negativos.
- Valores repetidos.
- Árbol muy profundo: riesgo de recursión.
- Cadena vacía o datos corruptos.

### Complejidad objetivo

- Tiempo: O(n).
- Espacio: O(n) para la cadena y la estructura auxiliar.

### Errores comunes

- No representar los `null` y perder la estructura.
- Usar un delimitador que aparece en los valores.
- No consumir los tokens en el orden correcto.
- Confundir el recorrido usado al serializar con el usado al deserializar.
- Ignorar árboles vacíos o valores negativos.

---

## Reto 19 — Productor-Consumidor

Archivo: [`Reto19_ProductorConsumidor.java`](../src/entrevista/nivel4/Reto19_ProductorConsumidor.java)

### Objetivo de aprendizaje

Coordinar hilos con un recurso compartido y condiciones de espera.

### Preguntas guía

- ¿Qué condición debe esperar un productor?
- ¿Qué condición debe esperar un consumidor?
- ¿Por qué debo esperar dentro de un `while` y no de un `if`?
- ¿Qué pasa si uso `notify` en lugar de `notifyAll`?
- ¿Qué recursos se comparten y quién los protege?
- ¿Cómo evito perder elementos o duplicarlos?

### Enfoque conceptual

Protege la cola con un monitor (`synchronized`) o un `ReentrantLock`. El
productor espera mientras la cola esté llena; el consumidor espera mientras esté
vacía. Tras cada operación, notifica a los hilos en espera. Alternativamente,
usa una `BlockingQueue`, que ya implementa esta coordinación.

### Casos límite

- Capacidad 1.
- Varios productores y varios consumidores.
- Productores más rápidos que consumidores y viceversa.
- Interrupciones de hilos.
- Cierre ordenado del sistema.
- Cola vacía al intentar consumir.
- Cola llena al intentar producir.

### Complejidad objetivo

- Cada operación: O(1) amortizado.
- Espacio: O(capacidad).

### Errores comunes

- Usar `if` en lugar de `while` al esperar.
- Usar `notify` cuando hay dos condiciones distintas.
- Hacer trabajo pesado mientras se tiene el lock.
- No restaurar el flag de interrupción.
- Provocar deadlocks por orden de adquisición de locks.
- No apagar los hilos de forma ordenada.

---

## Reto 20 — Thread-safe Singleton

Archivo: [`Reto20_ThreadSafeSingleton.java`](../src/entrevista/nivel4/Reto20_ThreadSafeSingleton.java)

### Objetivo de aprendizaje

Entender inicialización perezosa, visibilidad de memoria y creación segura de
instancias.

### Preguntas guía

- ¿Qué puede pasar si dos hilos comprueban `instancia == null` a la vez?
- ¿Por qué `synchronized` en el método resuelve el problema?
- ¿Qué aporta `volatile` en double-checked locking?
- ¿Por qué el holder idiom es thread-safe sin sincronización explícita?
- ¿Qué problemas tienen la reflexión y la serialización con singleton?
- ¿Es realmente necesario un singleton?

### Enfoque conceptual

Opciones válidas:

1. `getInstance()` sincronizado: simple y correcto, pero serializa llamadas.
2. Double-checked locking con campo `volatile`: inicialización perezosa y
   sincronización solo en la primera creación.
3. Holder idiom: una clase estática interna contiene la instancia; la JVM
   garantiza la inicialización segura.
4. `enum` singleton: robusto frente a reflexión y serialización.

### Casos límite

- Muchos hilos llamando por primera vez al mismo tiempo.
- Reflexión intentando invocar el constructor privado.
- Serialización y deserialización de la instancia.
- Varios class loaders.
- Reinicio de la aplicación.

### Complejidad objetivo

- `getInstance()`: O(1).
- Espacio: O(1).

### Errores comunes

- Double-checked locking sin `volatile`.
- Sincronizar sobre un objeto distinto del que se usa para proteger.
- Devolver una instancia nueva en cada llamada.
- Constructor público.
- Ignorar los ataques por reflexión o serialización cuando el contexto importa.

---

## Autoevaluación del nivel

- [ ] Puedo optimizar soluciones de O(n) espacio a O(1).
- [ ] Entiendo la búsqueda binaria sobre particiones.
- [ ] Diseño formatos de serialización sin ambigüedades.
- [ ] Implemento productor-consumidor sin condiciones de carrera.
- [ ] Explico las variantes de singleton y sus riesgos.
- [ ] Sé comunicar trade-offs, no solo escribir código.
