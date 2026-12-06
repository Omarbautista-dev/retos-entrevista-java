# Nivel 3 — Difícil

**Objetivo del nivel:** combinar estructuras de datos y algoritmos sobre grafos,
programación dinámica, heaps y diseño de componentes.

Al terminar este nivel deberías poder:

- Modelar una cuadrícula o una lista de prerrequisitos como un grafo.
- Detectar ciclos y hacer ordenamiento topológico.
- Definir estados y transiciones de programación dinámica.
- Diseñar una estructura con operaciones O(1) usando varias estructuras juntas.
- Elegir entre varias estructuras según sus complejidades.

---

## Reto 11 — Number of Islands

Archivo: [`Reto11_NumberOfIslands.java`](../src/entrevista/nivel3/Reto11_NumberOfIslands.java)

### Objetivo de aprendizaje

Recorrer una cuadrícula como grafo implícito con DFS o BFS.

### Preguntas guía

- ¿Cuándo encuentro una isla nueva?
- Una vez encontrada, ¿cómo marco todas sus celdas conectadas?
- ¿Qué vecinos tiene una celda?
- ¿Puedo modificar la cuadrícula o necesito una matriz de visitados?
- ¿Qué pasa con una isla enorme y DFS recursivo?

### Enfoque conceptual

Recorre todas las celdas. Cuando veas tierra no visitada, incrementa el
contador y lanza un DFS/BFS que visite toda la isla. Para evitar revisitar,
marca las celdas como agua o usa una matriz de visitados.

### Casos límite

- Cuadrícula vacía.
- Todo agua.
- Todo tierra.
- Islas que se tocan solo en diagonal: no se conectan.
- Una sola fila o una sola columna.
- Isla muy grande: cuidado con la profundidad de la recursión.

### Complejidad objetivo

- Tiempo: O(filas × columnas).
- Espacio: O(filas × columnas) en el peor caso.

### Errores comunes

- Marcar visitado después de encolar, generando duplicados.
- No comprobar límites antes de acceder a vecinos.
- Contar celdas en lugar de islas.
- Considerar diagonales como conexiones.
- Usar DFS recursivo sin advertir el riesgo de `StackOverflow`.

---

## Reto 12 — Coin Change

Archivo: [`Reto12_CoinChange.java`](../src/entrevista/nivel3/Reto12_CoinChange.java)

### Objetivo de aprendizaje

Plantear una DP bottom-up con un estado claro.

### Preguntas guía

- ¿Qué significa exactamente `dp[i]`?
- ¿Cuál es el caso base?
- ¿Cómo se calcula `dp[i]` a partir de estados anteriores?
- ¿Qué valor representa "imposible"?
- ¿Por qué un enfoque voraz no siempre funciona?
- ¿Importa el orden de los bucles?

### Enfoque conceptual

Define `dp[i]` como el mínimo de monedas para formar la cantidad `i`.
Inicializa `dp[0] = 0` y el resto con infinito. Para cada cantidad, prueba cada
moneda que no supere la cantidad: `dp[i] = min(dp[i], dp[i - moneda] + 1)`.
La respuesta es `dp[amount]` o `-1` si sigue siendo infinito.

### Casos límite

- `amount = 0`.
- Moneda mayor que la cantidad.
- Cantidad imposible.
- Una sola moneda.
- Monedas repetidas o desordenadas.
- Cantidades grandes: evita desbordamientos al sumar.

### Complejidad objetivo

- Tiempo: O(amount × número de monedas).
- Espacio: O(amount).

### Errores comunes

- Usar voraz y fallar con denominaciones como `[1, 3, 4]`.
- Olvidar inicializar `dp[0]`.
- Devolver 0 en lugar de -1 cuando es imposible.
- Confundir "mínimo de monedas" con "número de combinaciones".
- Sumar 1 a un valor infinito sin comprobarlo.

---

## Reto 13 — LRU Cache

Archivo: [`Reto13_LRUCache.java`](../src/entrevista/nivel3/Reto13_LRUCache.java)

### Objetivo de aprendizaje

Combinar un `HashMap` y una lista doblemente enlazada para lograr O(1).

### Preguntas guía

- ¿Qué operación debe ser rápida: buscar, insertar, eliminar o mover al frente?
- ¿Qué estructura da búsqueda O(1)?
- ¿Qué estructura da inserción/eliminación O(1) en los extremos?
- ¿Cómo represento el orden de uso?
- ¿Qué pasa cuando actualizo una clave existente?
- ¿Cómo evito casos especiales al insertar y eliminar?

### Enfoque conceptual

Usa un `HashMap` de clave a nodo y una lista doblemente enlazada con nodos
centinela al inicio y al final. El frente es el más reciente; el final es el
menos reciente. En `get`, mueve el nodo al frente. En `put`, actualiza o inserta
al frente y, si se supera la capacidad, elimina el nodo anterior al centinela
final.

### Casos límite

- Capacidad 1.
- Actualizar una clave existente.
- `get` de una clave inexistente.
- Insertar cuando la caché está llena.
- Acceder a una clave para que deje de ser la menos usada.
- Capacidad 0 si el diseño lo permite.

### Complejidad objetivo

- `get` y `put`: O(1) promedio.
- Espacio: O(capacidad).

### Errores comunes

- No actualizar el orden en `get`.
- Olvidar eliminar la clave del mapa al expulsar un nodo.
- Duplicar nodos al actualizar una clave.
- Perder referencias por no usar centinelas.
- Implementar solo con `LinkedHashMap` sin saber explicar la versión manual.

---

## Reto 14 — Course Schedule

Archivo: [`Reto14_CourseSchedule.java`](../src/entrevista/nivel3/Reto14_CourseSchedule.java)

### Objetivo de aprendizaje

Detectar ciclos en un grafo dirigido y entender el ordenamiento topológico.

### Preguntas guía

- ¿Qué representa una arista `[a, b]`?
- ¿Qué significa que haya un ciclo?
- ¿Qué nodos puedo procesar primero?
- ¿Cómo sé cuántos prerrequisitos le faltan a cada curso?
- ¿Qué pasa si al final no procesé todos los cursos?
- ¿Cómo cambiaría el problema si pidieran un orden válido?

### Enfoque conceptual

Construye una lista de adyacencia y un arreglo de grados de entrada. Con Kahn,
encola los cursos con grado 0, procésalos y reduce el grado de sus dependientes.
Si un dependiente llega a 0, encólalo. Al final, si procesaste todos los cursos,
no hay ciclo. Con DFS, usa estados "no visitado", "en visita" y "terminado".

### Casos límite

- Sin prerrequisitos.
- Un curso sin aristas.
- Ciclo de dos o más cursos.
- Autorreferencia `[0, 0]`.
- Grafo desconectado.
- Aristas duplicadas.

### Complejidad objetivo

- Tiempo: O(V + E).
- Espacio: O(V + E).

### Errores comunes

- Invertir la dirección de la arista.
- Contar mal los grados de entrada.
- Solo buscar ciclos directos.
- No contar los cursos procesados.
- Ignorar aristas duplicadas que inflan el grado.

---

## Reto 15 — Merge k Sorted Lists

Archivo: [`Reto15_MergeKSortedLists.java`](../src/entrevista/nivel3/Reto15_MergeKSortedLists.java)

### Objetivo de aprendizaje

Usar una cola de prioridad para fusionar varias fuentes ordenadas.

### Preguntas guía

- Si tengo k cabezas, ¿cuál debe salir primero?
- ¿Qué estructura me da el mínimo de forma eficiente?
- ¿Cuándo añado el siguiente nodo de una lista?
- ¿Cómo manejo listas vacías o `null`?
- ¿Qué es mejor: comparar todas las cabezas en cada paso o usar un heap?

### Enfoque conceptual

Usa una `PriorityQueue` de nodos ordenada por valor. Inserta la cabeza de cada
lista no nula. Extrae el mínimo, añádelo al resultado y, si tiene siguiente,
insértalo en la cola. Usa un nodo dummy para simplificar la construcción.

### Casos límite

- `k = 0`.
- Todas las listas vacías.
- Una sola lista.
- Listas de longitudes muy distintas.
- Valores negativos y duplicados.
- `null` intercalados en el arreglo de listas.

### Complejidad objetivo

- Tiempo: O(N log k), donde N es el total de nodos.
- Espacio: O(k) para el heap.

### Errores comunes

- Añadir `null` a la cola.
- No insertar el siguiente nodo de la lista extraída.
- Usar un comparador incorrecto.
- Perder nodos al enlazar el resultado.
- Ignorar listas vacías en el arreglo.

---

## Autoevaluación del nivel

- [ ] Puedo modelar problemas de cuadrícula como grafos.
- [ ] Sé detectar ciclos con DFS y con Kahn.
- [ ] Defino estados de DP antes de escribir código.
- [ ] Entiendo por qué LRU necesita dos estructuras.
- [ ] Sé cuándo un heap mejora una solución de k listas.
- [ ] Puedo explicar las complejidades sin dudar.
